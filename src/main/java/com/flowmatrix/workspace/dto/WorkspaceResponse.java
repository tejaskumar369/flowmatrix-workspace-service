package com.flowmatrix.workspace.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class WorkspaceResponse {

    private Long id;
    private String name;
    private String code;
    private String description;
    private Long organizationId;
    private Long ownerId;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}