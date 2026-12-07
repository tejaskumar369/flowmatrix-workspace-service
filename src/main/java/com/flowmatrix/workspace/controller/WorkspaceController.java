package com.flowmatrix.workspace.controller;

import com.flowmatrix.workspace.dto.CreateWorkspaceRequest;
import com.flowmatrix.workspace.dto.WorkspaceResponse;
import com.flowmatrix.workspace.service.WorkspaceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workspaces")
public class WorkspaceController {

    private final WorkspaceService service;

    public WorkspaceController(WorkspaceService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkspaceResponse create(
            @Valid @RequestBody CreateWorkspaceRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<WorkspaceResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public WorkspaceResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/organization/{organizationId}")
    public List<WorkspaceResponse> getByOrganizationId(
            @PathVariable Long organizationId) {
        return service.getByOrganizationId(organizationId);
    }

    @PutMapping("/{id}")
    public WorkspaceResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CreateWorkspaceRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}