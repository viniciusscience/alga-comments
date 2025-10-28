package com.commentservice.br.converter;

import com.commentservice.br.entity.comment.CommentEntity;
import com.commentservice.br.model.CommentInput;
import com.commentservice.br.model.CommentOutput;

public interface CommentConverter {
    CommentEntity convertDtoToEntity(CommentInput commentInput);
    CommentOutput convertEntityToDto(CommentEntity commentEntity);
}
