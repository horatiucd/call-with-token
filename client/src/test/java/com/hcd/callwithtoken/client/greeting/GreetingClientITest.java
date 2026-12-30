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
class GreetingClientITest {

    private static ServiceStub service;

    @Autowired
    private GreetingClient greetingClient;

    @BeforeAll
    static void startService() throws IOException {
        service = new ServiceStub("call-with-token-client", "test-secret", Duration.ofMinutes(5));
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
    void shouldReturnGreetingWhenServiceRequiresToken() {
        var greeting = greetingClient.getGreeting();

        assertThat(greeting).isEqualTo(new Greeting("Hello from stub"));
    }

    @Test
    void shouldReuseTokenWhenCallingServiceRepeatedly() {
        greetingClient.getGreeting();
        greetingClient.getGreeting();

        assertThat(service.issuedTokens()).isEqualTo(1);
    }
}
