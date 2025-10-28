package com.commentservice.br.factory;

import org.springframework.web.client.RestClient;

public interface RestClientFactory {
    RestClient client();
}
