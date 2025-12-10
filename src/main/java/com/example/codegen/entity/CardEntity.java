package com.example.codegen.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cards")
public class CardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String listId;
    private String title;
    private String description;
    private String status;
    private String assignee;
    private LocalDateTime createdAt = LocalDateTime.now();
}
