package com.flowmatrix.workspace.service;

import com.flowmatrix.workspace.dto.CreateWorkspaceRequest;
import com.flowmatrix.workspace.dto.WorkspaceResponse;
import com.flowmatrix.workspace.entity.Workspace;
import com.flowmatrix.workspace.repository.WorkspaceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class WorkspaceService {

    private final WorkspaceRepository repository;

    public WorkspaceService(WorkspaceRepository repository) {
        this.repository = repository;
    }

    public WorkspaceResponse create(CreateWorkspaceRequest request) {

        String code = request.getCode().trim().toUpperCase();

        if (repository.existsByCode(code)) {
            throw new RuntimeException("Workspace code already exists");
        }

        Workspace workspace = Workspace.builder()
                .name(request.getName().trim())
                .code(code)
                .description(request.getDescription())
                .organizationId(request.getOrganizationId())
                .ownerId(request.getOwnerId())
                .active(true)
                .build();

        return mapToResponse(repository.save(workspace));
    }

    @Transactional(readOnly = true)
    public List<WorkspaceResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public WorkspaceResponse getById(Long id) {

        Workspace workspace = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));

        return mapToResponse(workspace);
    }

    @Transactional(readOnly = true)
    public List<WorkspaceResponse> getByOrganizationId(Long organizationId) {
        return repository.findByOrganizationId(organizationId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public WorkspaceResponse update(Long id, CreateWorkspaceRequest request) {

        Workspace workspace = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));

        String code = request.getCode().trim().toUpperCase();

        repository.findByCode(code)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException("Workspace code already exists");
                });

        workspace.setName(request.getName().trim());
        workspace.setCode(code);
        workspace.setDescription(request.getDescription());
        workspace.setOrganizationId(request.getOrganizationId());
        workspace.setOwnerId(request.getOwnerId());

        return mapToResponse(repository.save(workspace));
    }

    public void delete(Long id) {

        Workspace workspace = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));

        repository.delete(workspace);
    }

    private WorkspaceResponse mapToResponse(Workspace workspace) {

        return WorkspaceResponse.builder()
                .id(workspace.getId())
                .name(workspace.getName())
                .code(workspace.getCode())
                .description(workspace.getDescription())
                .organizationId(workspace.getOrganizationId())
                .ownerId(workspace.getOwnerId())
                .active(workspace.getActive())
                .createdAt(workspace.getCreatedAt())
                .updatedAt(workspace.getUpdatedAt())
                .build();
    }
}