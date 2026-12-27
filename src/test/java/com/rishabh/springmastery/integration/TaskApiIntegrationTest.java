package com.rishabh.springmastery.integration;

import com.rishabh.springmastery.SpringBackendMasteryApplication;
import com.rishabh.springmastery.domain.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(classes = SpringBackendMasteryApplication.class, webEnvironment = RANDOM_PORT)
class TaskApiIntegrationTest {
    private final HttpClient client = HttpClient.newHttpClient();

    @LocalServerPort int port;
    @Autowired TaskRepository repository;

    @BeforeEach
    void clearDatabase() {
        repository.deleteAll();
    }

    @Test
    void healthIsPublicButTaskApiRequiresAuthentication() throws Exception {
        assertEquals(200, send("GET", "/actuator/health", null, false, null).statusCode());
        assertEquals(401, send("GET", "/api/tasks", null, false, null).statusCode());
    }

    @Test
    void createsListsAndCompletesTaskThroughRealHttpJpaAndSecurityStack() throws Exception {
        String requestId = "integration-123";
        HttpResponse<String> created = send("POST", "/api/tasks",
                "{\"title\":\"Study transactions\",\"topic\":\"Spring\",\"priority\":5}",
                true, requestId);

        assertEquals(201, created.statusCode());
        assertEquals(requestId, created.headers().firstValue("X-Request-Id").orElseThrow());
        assertTrue(created.body().contains("\"completed\":false"));

        HttpResponse<String> listed = send("GET", "/api/tasks", null, true, null);
        assertEquals(200, listed.statusCode());
        assertTrue(listed.body().contains("Study transactions"));

        HttpResponse<String> completed = send("POST", "/api/tasks/1/complete", "", true, null);
        assertEquals(200, completed.statusCode());
        assertTrue(completed.body().contains("\"completed\":true"));
    }

    @Test
    void invalidRequestUsesStableProblemDetailContract() throws Exception {
        HttpResponse<String> response = send("POST", "/api/tasks",
                "{\"title\":\"\",\"topic\":\"Spring\",\"priority\":9}", true, null);

        assertEquals(400, response.statusCode());
        assertTrue(response.body().contains("Invalid request"));
    }

    private HttpResponse<String> send(String method,
                                      String path,
                                      String body,
                                      boolean authenticated,
                                      String requestId) throws Exception {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path))
                .header("Accept", "application/json");
        if (authenticated) {
            String credentials = Base64.getEncoder().encodeToString(
                    "learner:learn-local-only".getBytes(StandardCharsets.UTF_8));
            request.header("Authorization", "Basic " + credentials);
        }
        if (requestId != null) {
            request.header("X-Request-Id", requestId);
        }
        if (body == null) {
            request.method(method, HttpRequest.BodyPublishers.noBody());
        } else {
            request.header("Content-Type", "application/json")
                    .method(method, HttpRequest.BodyPublishers.ofString(body));
        }
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }
}
