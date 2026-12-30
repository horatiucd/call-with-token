package com.hcd.callwithtoken.service.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;

@Configuration(proxyBeanMethods = false)
class RegisteredClientConfiguration {

    private static final String CLIENT_ID = "call-with-token-client";

    // Registered here rather than via spring.security.oauth2.authorizationserver.* properties, as those
    // silently keep an unresolved placeholder as the secret, while @Value fails the startup.
    @Bean
    RegisteredClientRepository registeredClientRepository(@Value("${SERVICE_CLIENT_SECRET}") String clientSecret) {
        var client = RegisteredClient.withId(CLIENT_ID)
                .clientId(CLIENT_ID)
                .clientSecret("{noop}" + clientSecret)
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                .build();
        return new InMemoryRegisteredClientRepository(client);
    }
}
