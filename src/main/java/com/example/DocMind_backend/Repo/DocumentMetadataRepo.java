package com.example.DocMind_backend.Repo;

import com.example.DocMind_backend.Entity.DocumentMetaData;
import com.example.DocMind_backend.Entity.DocumentStatus;
import com.example.DocMind_backend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DocumentMetadataRepo extends JpaRepository<DocumentMetaData, UUID> {

    List<DocumentMetaData> findByStatus(DocumentStatus status);

    List<DocumentMetaData> findAllByOrderByCreatedAtDesc();

    List<DocumentMetaData> findByUserOrderByCreatedAtDesc(User user);

    Optional<DocumentMetaData> findByIdAndUser(UUID id, User user);
}
