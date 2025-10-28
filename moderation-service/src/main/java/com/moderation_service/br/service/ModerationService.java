package com.moderation_service.br.service;

import com.moderation_service.br.model.ModerationInput;
import com.moderation_service.br.model.ModerationOutput;

public interface ModerationService {

    ModerationOutput validateComment(ModerationInput moderationInput);
}
