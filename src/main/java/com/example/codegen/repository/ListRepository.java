package com.example.codegen.repository;

import com.example.codegen.entity.ListEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ListRepository extends JpaRepository<ListEntity, String> {
    List<ListEntity> findByBoardId(String boardId);
}