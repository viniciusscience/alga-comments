package com.commentservice.br.service.impl;

import com.commentservice.br.client.RestClientApi;
import com.commentservice.br.converter.CommentConverter;
import com.commentservice.br.entity.comment.CommentEntity;
import com.commentservice.br.model.CommentInput;
import com.commentservice.br.model.CommentOutput;
import com.commentservice.br.model.moderation.ModerationInput;
import com.commentservice.br.repository.CommentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final CommentConverter commentConverter;
    private final RestClientApi restClientApi;

    @Transactional
    @Override
    public CommentOutput create(CommentInput commentInput) {

        CommentEntity converter = commentConverter.convertDtoToEntity(commentInput);

        converter = commentRepository.save(converter);

        final var moderationInput = ModerationInput.builder()
                .text(converter.getText())
                .commentId(converter.getId())
                .build();

        final var output = restClientApi.validateComment(moderationInput);

        if (!output.isApproved()) throw new EntityNotFoundException("O comentário tem palavras proibidas.");

        return commentConverter.convertEntityToDto(converter);
    }

    @Transactional(readOnly = true)
    @Override
    public CommentOutput findById(UUID id) {
        CommentEntity converter = commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment not found"));
        return commentConverter.convertEntityToDto(converter);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<CommentOutput> pageable(Pageable pageable) {
        return commentRepository.findAll(pageable).map(commentConverter::convertEntityToDto);
    }
}
