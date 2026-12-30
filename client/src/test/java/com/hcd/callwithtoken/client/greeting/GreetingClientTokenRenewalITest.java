package com.hcd.callwithtoken.client.greeting;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.io.IOException;
import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "SERVICE_CLIENT_SECRET=test-secret")
class GreetingClientTokenRenewalITest {

    // Shorter than the 60 seconds before expiry at which Spring Security renews a token,
    // so every token issued is already due for renewal.
    private static final Duration TOKEN_LIFETIME = Duration.ofSeconds(30);

    private static ServiceStub service;

    @Autowired
    private GreetingClient greetingClient;

    @BeforeAll
    static void startService() throws IOException {
        service = new ServiceStub("call-with-token-client", "test-secret", TOKEN_LIFETIME);
    }

    @AfterAll
    static void stopService() {
        service.close();
    }

    @DynamicPropertySource
    static void serviceProperties(DynamicPropertyRegistry registry) {
        registry.add("service.base-url", () -> service.baseUrl());
    }

    @Test
    void shouldRequestNewTokenWhenTokenIsAboutToExpire() {
        var issuedTokensBefore = service.issuedTokens();

        greetingClient.getGreeting();
        greetingClient.getGreeting();

        assertThat(service.issuedTokens() - issuedTokensBefore).isEqualTo(2);
    }
}
