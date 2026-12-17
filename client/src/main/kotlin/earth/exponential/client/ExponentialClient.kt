package earth.exponential.client

import earth.exponential.client.apis.ClassesApi
import earth.exponential.client.apis.ContentApi
import earth.exponential.client.apis.ContractApi
import earth.exponential.client.infrastructure.ApiResponse
import earth.exponential.client.infrastructure.ClientError
import earth.exponential.client.infrastructure.Informational
import earth.exponential.client.infrastructure.Redirection
import earth.exponential.client.infrastructure.Serializer
import earth.exponential.client.infrastructure.ServerError
import earth.exponential.client.infrastructure.Success
import earth.exponential.client.models.Content
import earth.exponential.client.models.ContentClass
import earth.exponential.client.models.ContentClassList
import earth.exponential.client.models.ContentPage
import earth.exponential.client.models.Version
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.future.future
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.OkHttpClient
import java.io.Closeable
import java.util.concurrent.CompletableFuture

/**
 * The Exponential content REST API (`/api/content/v1`) for Kotlin and Java.
 *
 * Kotlin: every operation is a `suspend` function that runs the request on [dispatcher] (default [Dispatchers.IO]).
 * Java: every operation has an `...Async` variant that returns a [CompletableFuture], with overloads for the
 * optional parameters. The generated APIs ([contractApi], [contentApi], [classesApi]) stay available for blocking
 * calls with every parameter of the contract.
 *
 * An answer that is not a success throws [ExponentialApiException], with the RFC 9457 problem the server sent.
 *
 * ```kotlin
 * val client = ExponentialClient("https://www.example.com/api/content/v1")
 * val page = client.children(2, limit = 10)
 * ```
 *
 * @param baseUrl The API root of the installation, e.g. `https://www.example.com/api/content/v1`.
 * @param httpClient The OkHttp client to send the requests with; share one per application.
 * @param dispatcher Where the blocking requests run.
 */
class ExponentialClient @JvmOverloads constructor(
    baseUrl: String,
    httpClient: OkHttpClient = OkHttpClient(),
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) : Closeable {

    /** The API root, without a trailing slash. */
    val baseUrl: String = baseUrl.trimEnd('/')

    /** The generated contract operations (version, OpenAPI document), blocking. */
    val contractApi: ContractApi = ContractApi(this.baseUrl, httpClient)

    /** The generated content operations (content, locations, children, resolve, search), blocking. */
    val contentApi: ContentApi = ContentApi(this.baseUrl, httpClient)

    /** The generated class operations, blocking. */
    val classesApi: ClassesApi = ClassesApi(this.baseUrl, httpClient)

    private val scope = CoroutineScope(SupervisorJob() + dispatcher)

    // --- Kotlin: suspend functions -----------------------------------------------------------------------------

    /** The API version, the kernel version and the schema hashes (GET /version). */
    suspend fun version(): Version = versionResponse().require()

    /** [version] with the answer's status and headers (ETag, X-Exponential-Schema). */
    suspend fun versionResponse(): ExponentialResponse<Version> = send { contractApi.getVersionWithHttpInfo(ifNoneMatch = null) }

    /**
     * A content by its id (GET /content/{contentId}).
     *
     * @param lang The translation to read (eng-GB); default: the siteaccess languages in order.
     * @param imageAliases Comma separated image aliases each image field lists.
     */
    suspend fun content(contentId: Int, lang: String? = null, imageAliases: String? = null): Content =
        contentResponse(contentId, lang, imageAliases).require()

    /** [content], conditional: with [ifNoneMatch] (an ETag read before) the answer is [ExponentialResponse.notModified] when nothing changed. */
    suspend fun contentResponse(
        contentId: Int,
        lang: String? = null,
        imageAliases: String? = null,
        ifNoneMatch: String? = null,
    ): ExponentialResponse<Content> = send { contentApi.getContentWithHttpInfo(contentId, lang, imageAliases, ifNoneMatch) }

    /** A content by its remote id (GET /content/remote/{remoteId}). */
    suspend fun contentByRemoteId(remoteId: String, lang: String? = null, imageAliases: String? = null): Content =
        contentByRemoteIdResponse(remoteId, lang, imageAliases).require()

    /** [contentByRemoteId], conditional (see [contentResponse]). */
    suspend fun contentByRemoteIdResponse(
        remoteId: String,
        lang: String? = null,
        imageAliases: String? = null,
        ifNoneMatch: String? = null,
    ): ExponentialResponse<Content> =
        send { contentApi.getContentByRemoteIdWithHttpInfo(remoteId, lang, imageAliases, ifNoneMatch) }

    /** The content of a location (GET /locations/{locationId}). */
    suspend fun location(locationId: Int, lang: String? = null, imageAliases: String? = null): Content =
        locationResponse(locationId, lang, imageAliases).require()

    /** [location], conditional (see [contentResponse]). */
    suspend fun locationResponse(
        locationId: Int,
        lang: String? = null,
        imageAliases: String? = null,
        ifNoneMatch: String? = null,
    ): ExponentialResponse<Content> =
        send { contentApi.getLocationWithHttpInfo(locationId, lang, imageAliases, ifNoneMatch) }

    /**
     * The children of a location, a page at a time (GET /locations/{locationId}/children).
     *
     * @param cursor The [ContentPage.nextCursor] of the page before (instead of [offset]).
     * @param classes Comma separated class identifiers: only these.
     * @param depth How deep below the location (1 to 10, default 1).
     */
    suspend fun children(
        locationId: Int,
        lang: String? = null,
        imageAliases: String? = null,
        limit: Int? = null,
        offset: Int? = null,
        cursor: String? = null,
        sort: ContentApi.SortListChildren? = null,
        order: ContentApi.OrderListChildren? = null,
        classes: String? = null,
        depth: Int? = null,
    ): ContentPage = send {
        contentApi.listChildrenWithHttpInfo(locationId, lang, imageAliases, limit, offset, cursor, sort, order, classes, depth, ifNoneMatch = null)
    }.require()

    /** The content at a URL alias of the site, e.g. `/About-us` (GET /resolve?urlAlias=). */
    suspend fun resolve(path: String, lang: String? = null, imageAliases: String? = null): Content =
        resolveResponse(path, lang, imageAliases).require()

    /** [resolve], conditional (see [contentResponse]). */
    suspend fun resolveResponse(
        path: String,
        lang: String? = null,
        imageAliases: String? = null,
        ifNoneMatch: String? = null,
    ): ExponentialResponse<Content> = send {
        // both names: a kernel before the 6.0.15 contract knows only path; a current one takes urlAlias when both are sent
        contentApi.resolvePathWithHttpInfo(urlAlias = path, path = path, lang = lang, imageAliases = imageAliases, ifNoneMatch = ifNoneMatch)
    }

    /** A full text search (GET /search). */
    suspend fun search(
        q: String,
        classes: String? = null,
        parentLocationId: Int? = null,
        lang: String? = null,
        imageAliases: String? = null,
        limit: Int? = null,
        offset: Int? = null,
        cursor: String? = null,
    ): ContentPage = send {
        contentApi.searchWithHttpInfo(q, classes, parentLocationId, lang, imageAliases, limit, offset, cursor, ifNoneMatch = null)
    }.require()

    /** Every content class the API exposes (GET /classes). */
    suspend fun contentClasses(): ContentClassList = send { classesApi.listClassesWithHttpInfo(ifNoneMatch = null) }.require()

    /** A content class by its identifier (GET /classes/{identifier}). */
    suspend fun contentClass(identifier: String): ContentClass =
        send { classesApi.getClassWithHttpInfo(identifier, ifNoneMatch = null) }.require()

    // --- Java: CompletableFuture variants ----------------------------------------------------------------------

    /** [version] for Java. */
    fun versionAsync(): CompletableFuture<Version> = scope.future { version() }

    /** [content] for Java. */
    @JvmOverloads
    fun contentAsync(contentId: Int, lang: String? = null, imageAliases: String? = null): CompletableFuture<Content> =
        scope.future { content(contentId, lang, imageAliases) }

    /** [contentResponse] for Java. */
    @JvmOverloads
    fun contentResponseAsync(
        contentId: Int,
        lang: String? = null,
        imageAliases: String? = null,
        ifNoneMatch: String? = null,
    ): CompletableFuture<ExponentialResponse<Content>> =
        scope.future { contentResponse(contentId, lang, imageAliases, ifNoneMatch) }

    /** [contentByRemoteId] for Java. */
    @JvmOverloads
    fun contentByRemoteIdAsync(remoteId: String, lang: String? = null, imageAliases: String? = null): CompletableFuture<Content> =
        scope.future { contentByRemoteId(remoteId, lang, imageAliases) }

    /** [location] for Java. */
    @JvmOverloads
    fun locationAsync(locationId: Int, lang: String? = null, imageAliases: String? = null): CompletableFuture<Content> =
        scope.future { location(locationId, lang, imageAliases) }

    /** [children] for Java. */
    @JvmOverloads
    fun childrenAsync(
        locationId: Int,
        lang: String? = null,
        imageAliases: String? = null,
        limit: Int? = null,
        offset: Int? = null,
        cursor: String? = null,
        sort: ContentApi.SortListChildren? = null,
        order: ContentApi.OrderListChildren? = null,
        classes: String? = null,
        depth: Int? = null,
    ): CompletableFuture<ContentPage> =
        scope.future { children(locationId, lang, imageAliases, limit, offset, cursor, sort, order, classes, depth) }

    /** [resolve] for Java. */
    @JvmOverloads
    fun resolveAsync(path: String, lang: String? = null, imageAliases: String? = null): CompletableFuture<Content> =
        scope.future { resolve(path, lang, imageAliases) }

    /** [search] for Java. */
    @JvmOverloads
    fun searchAsync(
        q: String,
        classes: String? = null,
        parentLocationId: Int? = null,
        lang: String? = null,
        imageAliases: String? = null,
        limit: Int? = null,
        offset: Int? = null,
        cursor: String? = null,
    ): CompletableFuture<ContentPage> =
        scope.future { search(q, classes, parentLocationId, lang, imageAliases, limit, offset, cursor) }

    /** [contentClasses] for Java. */
    fun contentClassesAsync(): CompletableFuture<ContentClassList> = scope.future { contentClasses() }

    /** [contentClass] for Java. */
    fun contentClassAsync(identifier: String): CompletableFuture<ContentClass> = scope.future { contentClass(identifier) }

    /** Cancels the futures still running. The [OkHttpClient] is the caller's and stays open. */
    override fun close() {
        scope.cancel()
    }

    private suspend fun <T> send(call: () -> ApiResponse<T?>): ExponentialResponse<T> = withContext(dispatcher) {
        when (val response = call()) {
            is Success<*> -> {
                @Suppress("UNCHECKED_CAST")
                ExponentialResponse(response.data as T?, response.statusCode, response.headers)
            }
            // OkHttp counts 304 neither as a success nor as a redirect, so the generated client files it as an error
            is ServerError<*> -> notModifiedOr(response.statusCode, response.headers) {
                ExponentialApiException.from(response.statusCode, response.body as String?, response.headers, response.message)
            }
            is ClientError<*> -> throw ExponentialApiException.from(response.statusCode, response.body as String?, response.headers, response.message)
            is Redirection<*> -> notModifiedOr(response.statusCode, response.headers) {
                ExponentialApiException(response.statusCode, null, null, null, response.headers, "Redirection ${response.statusCode}")
            }
            is Informational<*> -> throw ExponentialApiException(
                response.statusCode, null, null, null, response.headers, "Informational ${response.statusCode}",
            )
            else -> throw IllegalStateException("Unknown response ${response.responseType}")
        }
    }

    private fun <T> notModifiedOr(
        statusCode: Int,
        headers: Map<String, List<String>>,
        error: () -> ExponentialApiException,
    ): ExponentialResponse<T> = if (statusCode == 304) ExponentialResponse(null, statusCode, headers) else throw error()

    companion object {
        /** A client for the API root [baseUrl] with a new OkHttp client. */
        @JvmStatic
        fun create(baseUrl: String): ExponentialClient = ExponentialClient(baseUrl)

        /** A client for the API root [baseUrl] that sends its requests with [httpClient]. */
        @JvmStatic
        fun create(baseUrl: String, httpClient: OkHttpClient): ExponentialClient = ExponentialClient(baseUrl, httpClient)

        /**
         * The schema hash of the contract this client was generated from (`schemaHash` of schema/SOURCE.json). When the
         * server's `X-Exponential-Schema` differs, the installation serves a newer contract.
         */
        @JvmStatic
        val schemaHash: String by lazy {
            val source = ExponentialClient::class.java.getResourceAsStream("/earth/exponential/client/SOURCE.json")
                ?: error("SOURCE.json is missing from the client jar")
            val json = source.bufferedReader().use { it.readText() }
            Serializer.kotlinxSerializationJson.parseToJsonElement(json).jsonObject["schemaHash"]!!.jsonPrimitive.content
        }    }
}
