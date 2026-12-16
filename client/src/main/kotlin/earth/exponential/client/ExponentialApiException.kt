package earth.exponential.client

import earth.exponential.client.infrastructure.Serializer
import earth.exponential.client.models.Problem
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.decodeFromJsonElement

/**
 * An answer that is not a success: the status and the RFC 9457 problem the server sent (application/problem+json).
 *
 * [problem] is the typed problem when the body is one this client knows; [code], [title], [detail] and [requestId]
 * are read from the body even when its `code` is newer than this client.
 */
class ExponentialApiException(
    /** The HTTP status code. */
    val statusCode: Int,
    /** The typed problem, when the body is one. */
    val problem: Problem?,
    /** The problem's `code` (not_found, forbidden, rate_limited ...). */
    val code: String?,
    /** The body as the server sent it. */
    val body: String?,
    /** The headers, by lower case name. */
    val headers: Map<String, List<String>>,
    message: String,
) : RuntimeException(message) {

    /** The problem's `requestId`, to find the request in the server's log. */
    val requestId: String? get() = problem?.requestId ?: field("requestId")

    /** The problem's `detail`. */
    val detail: String? get() = problem?.detail ?: field("detail")

    /** Seconds to wait before the next request, from Retry-After (429 Too Many Requests). */
    val retryAfterSeconds: Long?
        get() = headers.entries.firstOrNull { it.key.equals("Retry-After", ignoreCase = true) }
            ?.value?.firstOrNull()?.trim()?.toLongOrNull()

    private fun field(name: String): String? = runCatching {
        (Serializer.kotlinxSerializationJson.parseToJsonElement(body!!) as JsonObject)[name]
            ?.let { it as? JsonPrimitive }?.contentOrNull
    }.getOrNull()

    companion object {
        internal fun from(
            statusCode: Int,
            body: String?,
            headers: Map<String, List<String>>,
            message: String?,
        ): ExponentialApiException {
            val json = runCatching { Serializer.kotlinxSerializationJson.parseToJsonElement(body!!) as JsonObject }.getOrNull()
            val problem = json?.let { runCatching { Serializer.kotlinxSerializationJson.decodeFromJsonElement<Problem>(it) }.getOrNull() }
            val code = (json?.get("code") as? JsonPrimitive)?.contentOrNull
            val title = (json?.get("title") as? JsonPrimitive)?.contentOrNull ?: message?.takeIf { it.isNotBlank() }
            val text = buildString {
                append(statusCode)
                if (title != null) append(' ').append(title)
                if (code != null) append(" (").append(code).append(')')
            }
            return ExponentialApiException(statusCode, problem, code, body, headers, text)
        }
    }
}
