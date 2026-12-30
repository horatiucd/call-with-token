package com.hcd.callwithtoken.service.greeting;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "SERVICE_CLIENT_SECRET=test-secret")
@AutoConfigureMockMvc
class GreetingControllerITest {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void shouldGreetWhenTokenIsValid() throws Exception {
        String tokenResponse = requestToken("test-secret").getResponse().getContentAsString();
        String token = JsonPath.read(tokenResponse, "$.access_token");

        var result = mvc.get().uri("/greeting")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .exchange();

        assertThat(result).hasStatusOk()
                .bodyJson().extractingPath("$.message").isEqualTo("Hello from service!");
    }

    @Test
    void shouldRejectGreetingWhenTokenIsMissing() {
        assertThat(mvc.get().uri("/greeting")).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void shouldRejectGreetingWhenTokenIsInvalid() {
        assertThat(mvc.get().uri("/greeting").header(HttpHeaders.AUTHORIZATION, "Bearer invalid"))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void shouldNotIssueTokenWhenClientSecretIsWrong() {
        assertThat(requestToken("wrong-secret")).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    private MvcTestResult requestToken(String clientSecret) {
        return mvc.post().uri("/oauth2/token")
                .headers(headers -> headers.setBasicAuth("call-with-token-client", clientSecret))
                .param("grant_type", "client_credentials")
                .exchange();
    }
}
