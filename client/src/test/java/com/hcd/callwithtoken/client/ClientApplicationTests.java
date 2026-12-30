package com.hcd.callwithtoken.client;

import org.junit.jupiter.api.Test;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest(properties = "SERVICE_CLIENT_SECRET=test-secret")
class ClientApplicationTests {

    @MockitoBean(name = "greetingRunner")
    private ApplicationRunner greetingRunner;

    @Test
    void contextLoads() {
    }

}
