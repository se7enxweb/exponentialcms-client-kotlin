package earth.exponential.client

/**
 * An answer of the API with its status and headers.
 *
 * [value] is null only when the answer is [notModified] (304, after a conditional request with If-None-Match).
 */
class ExponentialResponse<T>(
    /** The decoded body; null when [notModified]. */
    val value: T?,
    /** The HTTP status code. */
    val statusCode: Int,
    /** The headers, by lower case name. */
    val headers: Map<String, List<String>>,
) {
    /** True for 304 Not Modified: what was read before with [etag] is still current. */
    val notModified: Boolean get() = statusCode == 304

    /** The ETag, to send as If-None-Match next time. */
    val etag: String? get() = header("ETag")

    /** The schema hash of the server's contract (X-Exponential-Schema); compare it with [ExponentialClient.schemaHash]. */
    val schemaHash: String? get() = header("X-Exponential-Schema")

    /** The cache tags of the answer (X-Exponential-Cache-Tags), for a cache that purges by tag. */
    val cacheTags: List<String>
        get() = header("X-Exponential-Cache-Tags")?.split(',', ' ')?.filter { it.isNotBlank() }.orEmpty()

    /** The first value of a header, by any case of its name. */
    fun header(name: String): String? =
        headers.entries.firstOrNull { it.key.equals(name, ignoreCase = true) }?.value?.firstOrNull()

    /** The value; throws when the answer is [notModified]. */
    fun require(): T = value ?: throw IllegalStateException("The answer has no body (status $statusCode)")

    override fun toString(): String = "ExponentialResponse(statusCode=$statusCode, value=$value)"
}
