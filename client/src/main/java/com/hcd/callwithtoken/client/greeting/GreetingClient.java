package com.hcd.callwithtoken.client.greeting;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
class GreetingClient {

    private final RestClient serviceRestClient;

    GreetingClient(RestClient serviceRestClient) {
        this.serviceRestClient = serviceRestClient;
    }

    Greeting getGreeting() {
        return serviceRestClient.get()
                .uri("/greeting")
                .retrieve()
                .body(Greeting.class);
    }
}
