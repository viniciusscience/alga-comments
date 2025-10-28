package com.commentservice.br.service.impl;

import com.commentservice.br.model.CommentInput;
import com.commentservice.br.model.CommentOutput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CommentService {
    CommentOutput create(CommentInput commentInput);
    CommentOutput findById(UUID id);
    Page<CommentOutput> pageable(Pageable pageable);
}
