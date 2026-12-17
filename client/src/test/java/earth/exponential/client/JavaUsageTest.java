package earth.exponential.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import earth.exponential.client.models.ContentPage;
import earth.exponential.client.models.Version;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.Test;

/** The client as a Java application uses it: static factories, overloads and CompletableFuture. */
class JavaUsageTest {
    private static String fixture(String name) throws Exception {
        return new String(
                Files.readAllBytes(Paths.get(JavaUsageTest.class.getResource("/fixtures/" + name).toURI())),
                StandardCharsets.UTF_8);
    }

    @Test
    void javaCallsTheClient() throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.enqueue(new MockResponse().setHeader("Content-Type", "application/json").setBody(fixture("version.json")));
            server.enqueue(new MockResponse().setHeader("Content-Type", "application/json").setBody(fixture("children.json")));
            server.enqueue(new MockResponse().setHeader("Content-Type", "application/json").setBody(fixture("version.json")));
            server.enqueue(new MockResponse().setResponseCode(404).setBody(fixture("not-found.json")));
            server.start();

            try (ExponentialClient client =
                    ExponentialClient.create(server.url("/api/content/v1").toString(), new OkHttpClient())) {
                Version version = client.versionAsync().get(10, TimeUnit.SECONDS);
                assertEquals("6.0.15stable", version.getKernel());

                ContentPage page = client.childrenAsync(2, null, null, 1).get(10, TimeUnit.SECONDS);
                assertEquals(3, page.getTotal());
                assertEquals("/api/content/v1/version", server.takeRequest().getPath());
                assertEquals("1", server.takeRequest().getRequestUrl().queryParameter("limit"));

                // the generated API, blocking (null: no If-None-Match)
                assertEquals(1, client.getContractApi().getVersion(null).getApi());
                server.takeRequest();

                ExecutionException failure = null;
                try {
                    client.contentAsync(999).get(10, TimeUnit.SECONDS);
                } catch (ExecutionException e) {
                    failure = e;
                }
                assertNotNull(failure);
                assertTrue(failure.getCause() instanceof ExponentialApiException);
                assertEquals(404, ((ExponentialApiException) failure.getCause()).getStatusCode());
            }
            assertEquals(12, ExponentialClient.getSchemaHash().length());
        }
    }
}
