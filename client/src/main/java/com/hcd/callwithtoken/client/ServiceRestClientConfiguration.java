package com.hcd.callwithtoken.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.AuthorizedClientServiceOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.client.OAuth2ClientHttpRequestInterceptor;
import org.springframework.web.client.RestClient;

@Configuration(proxyBeanMethods = false)
class ServiceRestClientConfiguration {

    private static final String REGISTRATION_ID = "service";

    @Bean
    OAuth2AuthorizedClientManager authorizedClientManager(ClientRegistrationRepository registrations,
                                                          OAuth2AuthorizedClientService authorizedClients) {
        return new AuthorizedClientServiceOAuth2AuthorizedClientManager(registrations, authorizedClients);
    }

    @Bean
    RestClient serviceRestClient(RestClient.Builder builder,
                                 OAuth2AuthorizedClientManager authorizedClientManager,
                                 @Value("${service.base-url}") String baseUrl) {
        var tokenInterceptor = new OAuth2ClientHttpRequestInterceptor(authorizedClientManager);
        tokenInterceptor.setClientRegistrationIdResolver(_ -> REGISTRATION_ID);
        return builder
                .baseUrl(baseUrl)
                .requestInterceptor(tokenInterceptor)
                .build();
    }
}
