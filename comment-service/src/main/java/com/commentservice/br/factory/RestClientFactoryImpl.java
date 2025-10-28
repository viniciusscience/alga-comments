package com.commentservice.br.factory;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RestClientFactoryImpl implements RestClientFactory {

    private RestClient restClient;

    public RestClientFactoryImpl(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.baseUrl("http://localhost:8081/api/moderate").build();

    }

    @Override
    public RestClient client() {
        return restClient;
    }
}
