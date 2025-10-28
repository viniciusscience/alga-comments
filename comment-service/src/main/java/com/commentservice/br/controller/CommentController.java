package com.commentservice.br.controller;

import com.commentservice.br.model.CommentInput;
import com.commentservice.br.model.CommentOutput;
import com.commentservice.br.service.impl.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentOutput> createComment(@RequestBody CommentInput commentInput) {
        return ResponseEntity.ok(commentService.create(commentInput));
    }

    @GetMapping
    public ResponseEntity<Page<CommentOutput>> getComments(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(commentService.pageable(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentOutput> getComment(@PathVariable UUID id) {
        return ResponseEntity.ok(commentService.findById(id));
    }
}
