package com.example.codegen.mapper;

import com.example.codegen.entity.BoardEntity;
import com.example.codegen.model.Board;
import com.example.codegen.model.BoardInput;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class BoardMapper {

    public static Board toModel(BoardEntity entity) {
        Board b = new Board();
        b.setId(entity.getId());
        b.setName(entity.getName());
        b.setDescription(entity.getDescription());
        b.setCreatedAt(entity.getCreatedAt().atOffset(ZoneOffset.UTC));
        return b;
    }

    public static BoardEntity toEntity(BoardInput input) {
        BoardEntity e = new BoardEntity();
        e.setName(input.getName());
        e.setDescription(input.getDescription());
        return e;
    }
}
