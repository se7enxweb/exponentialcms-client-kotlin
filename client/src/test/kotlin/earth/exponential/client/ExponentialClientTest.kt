package earth.exponential.client

import earth.exponential.client.apis.ContentApi
import earth.exponential.client.models.Problem
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.util.concurrent.TimeUnit
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ExponentialClientTest {
    private lateinit var server: MockWebServer
    private lateinit var client: ExponentialClient

    @BeforeEach
    fun start() {
        server = MockWebServer()
        server.start()
        client = ExponentialClient(server.url("/api/content/v1/").toString())
    }

    @AfterEach
    fun stop() {
        client.close()
        server.shutdown()
    }

    private fun fixture(name: String): String =
        javaClass.getResource("/fixtures/$name")!!.readText()

    private fun json(name: String, status: Int = 200) = MockResponse()
        .setResponseCode(status)
        .setHeader("Content-Type", if (status < 400) "application/json" else "application/problem+json")
        .setBody(fixture(name))

    @Test
    fun `version reads the contract and the schema hash header`() = runTest {
        server.enqueue(json("version.json").setHeader("X-Exponential-Schema", "89e87004e090").setHeader("ETag", "\"v1\""))

        val response = client.versionResponse()
        val version = response.require()

        assertEquals(1, version.api)
        assertEquals("6.0.15stable", version.kernel)
        assertEquals(95, version.classes)
        assertEquals(true, version.graphql.enabled)
        assertEquals("89e87004e090", response.schemaHash)
        assertEquals("\"v1\"", response.etag)
        val request = server.takeRequest(5, TimeUnit.SECONDS)!!
        assertEquals("/api/content/v1/version", request.path)
        assertEquals("application/json, application/problem+json", request.getHeader("Accept"))
    }

    @Test
    fun `content sends the translation and image aliases and keeps free form fields`() = runTest {
        server.enqueue(json("content.json"))

        val content = client.content(57, lang = "ger-DE", imageAliases = "small,large")

        assertEquals("About us", content.name)
        assertEquals(59, content.location?.id)
        val fields = content.fields.jsonObject
        assertEquals("About us", fields["title"]!!.jsonPrimitive.content)
        assertEquals("Who we are.", (fields["intro"] as JsonObject)["text"]!!.jsonPrimitive.content)
        assertEquals(2, (fields["tags"] as JsonArray).size)
        assertEquals(JsonNull, fields["image"])
        val url = server.takeRequest().requestUrl!!
        assertEquals("/api/content/v1/content/57", url.encodedPath)
        assertEquals("ger-DE", url.queryParameter("lang"))
        assertEquals("small,large", url.queryParameter("imageAliases"))
    }

    @Test
    fun `children pages with sort, order, classes and the cursor`() = runTest {
        server.enqueue(json("children.json"))

        val page = client.children(
            2,
            limit = 1,
            cursor = "abc",
            sort = ContentApi.SortListChildren.PUBLISHED,
            order = ContentApi.OrderListChildren.DESC,
            classes = "article,folder",
            depth = 2,
        )

        assertEquals(3, page.total)
        assertEquals("bG9jOjU5", page.nextCursor)
        assertNull(page.items.single().location)
        val url = server.takeRequest().requestUrl!!
        assertEquals("/api/content/v1/locations/2/children", url.encodedPath)
        assertEquals("1", url.queryParameter("limit"))
        assertEquals("abc", url.queryParameter("cursor"))
        assertEquals("PUBLISHED", url.queryParameter("sort"))
        assertEquals("DESC", url.queryParameter("order"))
        assertEquals("article,folder", url.queryParameter("class"))
        assertEquals("2", url.queryParameter("depth"))
    }

    @Test
    fun `resolve and search send their query`() = runTest {
        server.enqueue(json("content.json"))
        server.enqueue(json("children.json"))

        assertEquals(57, client.resolve("/About-us").id)
        assertEquals(1, client.search("team", classes = "article", parentLocationId = 2).items.size)

        val resolve = server.takeRequest().requestUrl!!
        assertEquals("/About-us", resolve.queryParameter("urlAlias"))
        assertEquals("/About-us", resolve.queryParameter("path"))
        val search = server.takeRequest().requestUrl!!
        assertEquals("/api/content/v1/search", search.encodedPath)
        assertEquals("team", search.queryParameter("q"))
        assertEquals("article", search.queryParameter("class"))
        assertEquals("2", search.queryParameter("parentLocationId"))
    }

    @Test
    fun `a conditional request answers not modified`() = runTest {
        server.enqueue(MockResponse().setResponseCode(304).setHeader("ETag", "\"c57\""))

        val response = client.contentResponse(57, ifNoneMatch = "\"c57\"")

        assertTrue(response.notModified)
        assertNull(response.value)
        assertEquals("\"c57\"", server.takeRequest().getHeader("If-None-Match"))
    }

    @Test
    fun `a problem becomes an ExponentialApiException`() = runTest {
        server.enqueue(json("not-found.json", 404))

        val error = assertFailsWith<ExponentialApiException> { client.content(999) }

        assertEquals(404, error.statusCode)
        assertEquals(Problem.Code.NOT_FOUND, error.problem?.code)
        assertEquals("not_found", error.code)
        assertEquals("req-4711", error.requestId)
        assertEquals("No content with the id 999.", error.detail)
        assertTrue(error.message!!.contains("Not found"))
    }

    @Test
    fun `a problem code newer than the client is still read`() = runTest {
        server.enqueue(
            MockResponse().setResponseCode(429).setHeader("Retry-After", "30")
                .setBody("""{"type":"about:blank","title":"Slow down","status":429,"code":"quota_exceeded"}"""),
        )

        val error = assertFailsWith<ExponentialApiException> { client.contentClasses() }

        assertEquals(429, error.statusCode)
        assertNull(error.problem)
        assertEquals("quota_exceeded", error.code)
        assertEquals(30L, error.retryAfterSeconds)
    }

    @Test
    fun `a server error is an ExponentialApiException too`() = runTest {
        server.enqueue(MockResponse().setResponseCode(500).setBody("oops"))

        val error = assertFailsWith<ExponentialApiException> { client.version() }

        assertEquals(500, error.statusCode)
        assertEquals("oops", error.body)
    }

    @Test
    fun `the async variants complete the future`() {
        server.enqueue(json("content.json"))

        val content = client.locationAsync(59).get(10, TimeUnit.SECONDS)

        assertEquals(57, content.id)
        assertEquals("/api/content/v1/locations/59", server.takeRequest().requestUrl!!.encodedPath)
    }

    @Test
    fun `the schema hash of the generated contract travels in the jar`() {
        val source = java.io.File("../schema/SOURCE.json").readText()
        assertTrue(source.contains("\"${ExponentialClient.schemaHash}\""))
        assertEquals(12, ExponentialClient.schemaHash.length)
    }
}
