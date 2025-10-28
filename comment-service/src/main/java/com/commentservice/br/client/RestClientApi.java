package com.commentservice.br.client;

import com.commentservice.br.model.moderation.ModerationInput;
import com.commentservice.br.model.moderation.ModerationOutput;

import java.util.UUID;

public interface RestClientApi {
    ModerationOutput validateComment(ModerationInput moderationInput);
}
