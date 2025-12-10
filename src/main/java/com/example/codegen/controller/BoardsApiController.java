package com.example.codegen.controller;

import com.example.codegen.api.BoardsApi;
import com.example.codegen.entity.BoardEntity;
import com.example.codegen.mapper.BoardMapper;
import com.example.codegen.model.Board;
import com.example.codegen.model.BoardInput;
import com.example.codegen.repository.BoardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BoardsApiController implements BoardsApi {

    private final BoardRepository repo;

    public BoardsApiController(BoardRepository repo) {
        this.repo = repo;
    }

    @Override
    public ResponseEntity<List<Board>> getBoards() {
        List<Board> boards = repo.findAll()
                .stream()
                .map(BoardMapper::toModel)
                .toList();

        return ResponseEntity.ok(boards);
    }

    @Override
    public ResponseEntity<Board> createBoard(BoardInput body) {
        BoardEntity entity = BoardMapper.toEntity(body);
        BoardEntity saved = repo.save(entity);
        return ResponseEntity.status(201).body(BoardMapper.toModel(saved));
    }
}
