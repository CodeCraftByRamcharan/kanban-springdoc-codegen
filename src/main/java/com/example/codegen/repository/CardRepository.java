package com.example.codegen.repository;

import com.example.codegen.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CardRepository extends JpaRepository<CardEntity, String> {
    List<CardEntity> findByListId(String listId);
}
