package com.flowmatrix.workspace.repository;

import com.flowmatrix.workspace.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {

    Optional<Workspace> findByCode(String code);

    boolean existsByCode(String code);

    List<Workspace> findByOrganizationId(Long organizationId);

    List<Workspace> findByOrganizationIdAndActiveTrue(Long organizationId);
}