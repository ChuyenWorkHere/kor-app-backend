package com.korean.learningapp.repositories;

import com.korean.learningapp.entities.Folder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FolderRepository extends JpaRepository<Folder, Long> {

    Optional<Folder> findByIdAndUser_UserId(Long folderId, Long userId);

    Page<Folder> findAllByUser_UserId(Long userId, Pageable pageable);
}
