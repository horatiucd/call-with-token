package com.hcd.callwithtoken.client.greeting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
class GreetingRunner implements ApplicationRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(GreetingRunner.class);

    private final GreetingClient greetingClient;

    GreetingRunner(GreetingClient greetingClient) {
        this.greetingClient = greetingClient;
    }

    @Override
    public void run(ApplicationArguments args) {
        LOGGER.info("First call, token requested: {}", greetingClient.getGreeting().message());
        LOGGER.info("Second call, token reused: {}", greetingClient.getGreeting().message());
    }
}
