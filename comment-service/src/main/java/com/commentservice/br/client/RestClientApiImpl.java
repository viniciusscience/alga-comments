package com.commentservice.br.client;

import com.commentservice.br.factory.RestClientFactory;
import com.commentservice.br.model.moderation.ModerationInput;
import com.commentservice.br.model.moderation.ModerationOutput;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RestClientApiImpl implements RestClientApi {

    private RestClient restClient;

    public RestClientApiImpl(RestClientFactory restClientFactory) {
        this.restClient = restClientFactory.client();
    }

    @Override
    public ModerationOutput validateComment(ModerationInput moderationInput) {
        return restClient.post()
                .body(moderationInput)
                .retrieve()
                .body(ModerationOutput.class);
    }
}
