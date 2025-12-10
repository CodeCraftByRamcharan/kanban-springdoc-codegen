package com.example.codegen.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "lists")
public class ListEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String boardId;
    private String name;
    private Integer position;
}
