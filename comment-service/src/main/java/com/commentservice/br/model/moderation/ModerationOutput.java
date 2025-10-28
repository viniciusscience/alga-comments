package com.commentservice.br.model.moderation;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModerationOutput {
    private boolean approved;
    private String reason;
}
