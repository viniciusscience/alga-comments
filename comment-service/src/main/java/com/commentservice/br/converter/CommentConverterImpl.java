package com.commentservice.br.converter;

import com.commentservice.br.entity.comment.CommentEntity;
import com.commentservice.br.model.CommentInput;
import com.commentservice.br.model.CommentOutput;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CommentConverterImpl implements CommentConverter {

    private final ObjectMapper objectMapper;

    @Override
    public CommentEntity convertDtoToEntity(CommentInput commentInput) {
        return objectMapper.convertValue(commentInput, CommentEntity.class);
    }

    @Override
    public CommentOutput convertEntityToDto(CommentEntity commentEntity) {
        return objectMapper.convertValue(commentEntity, CommentOutput.class);
    }
}
