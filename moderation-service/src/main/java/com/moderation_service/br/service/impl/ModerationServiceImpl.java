package com.moderation_service.br.service.impl;

import com.moderation_service.br.model.ModerationInput;
import com.moderation_service.br.model.ModerationOutput;
import com.moderation_service.br.service.ModerationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModerationServiceImpl implements ModerationService {

    private static final List<String> MENSAGENS_PROIBIDAS = List.of("ódio", "xingamento");

    @Override
    public ModerationOutput validateComment(ModerationInput moderationInput) {

        if (MENSAGENS_PROIBIDAS.contains(moderationInput.getText())) return ModerationOutput.builder()
                .approved(false)
                .reason("O texto contém mensagem de ódio e xigamento")
                .build();

        return ModerationOutput.builder()
                .approved(true)
                .reason("O texto foi aprovado")
                .build();
    }
}
