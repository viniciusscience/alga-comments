package com.commentservice.br.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CommentInput {
    private String text;
    private String author;
}
