package com.example.it210_museum_artifact_management.repository;

import com.example.it210_museum_artifact_management.model.Artifact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtifactRepository extends JpaRepository<Artifact, Long> {
    List<Artifact> findAll();
    Optional<Artifact> findById(Long id);
    void deleteById(Long id);
}
