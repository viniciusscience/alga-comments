package com.moderation_service.br.controller;

import com.moderation_service.br.model.ModerationInput;
import com.moderation_service.br.model.ModerationOutput;
import com.moderation_service.br.service.ModerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/moderate")
@RequiredArgsConstructor
public class ModerationController {

    private final ModerationService moderationService;

    @PostMapping
    public ResponseEntity<ModerationOutput> validateComment(@RequestBody ModerationInput moderationInput) {
        return ResponseEntity.ok(moderationService.validateComment(moderationInput));
    }
}
