package com.hcd.callwithtoken.client.greeting;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

class ServiceStub implements AutoCloseable {

    private static final String TOKEN = "issued-token";

    private final HttpServer server;
    private final String expectedBasicAuthorization;
    private final Duration tokenLifetime;
    private final AtomicInteger issuedTokens = new AtomicInteger();

    ServiceStub(String clientId,
                String clientSecret,
                Duration tokenLifetime) throws IOException {
        this.tokenLifetime = tokenLifetime;
        expectedBasicAuthorization = "Basic " + HttpHeaders.encodeBasicAuth(clientId, clientSecret, StandardCharsets.UTF_8);
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/oauth2/token", this::issueToken);
        server.createContext("/greeting", this::greet);
        server.start();
    }

    String baseUrl() {
        return "http://localhost:" + server.getAddress().getPort();
    }

    int issuedTokens() {
        return issuedTokens.get();
    }

    @Override
    public void close() {
        server.stop(0);
    }

    private void issueToken(HttpExchange exchange) throws IOException {
        var form = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        if (isAuthorized(exchange, expectedBasicAuthorization) &&
                form.contains("grant_type=client_credentials")) {
            issuedTokens.incrementAndGet();
            respond(exchange, 200, """
                    {"access_token":"%s","token_type":"Bearer","expires_in":%d}""".formatted(TOKEN, tokenLifetime.toSeconds()));
        } else {
            respond(exchange, 401, """
                    {"error":"invalid_client"}""");
        }
    }

    private void greet(HttpExchange exchange) throws IOException {
        if (isAuthorized(exchange, "Bearer " + TOKEN)) {
            respond(exchange, 200, """
                    {"message":"Hello from stub"}""");
        } else {
            respond(exchange, 401, "{}");
        }
    }

    private boolean isAuthorized(HttpExchange exchange, String expectedAuthorization) {
        return expectedAuthorization.equals(exchange.getRequestHeaders().getFirst(HttpHeaders.AUTHORIZATION));
    }

    private void respond(HttpExchange exchange, int status, String json) throws IOException {
        var body = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
        exchange.sendResponseHeaders(status, body.length);
        exchange.getResponseBody().write(body);
        exchange.close();
    }
}
