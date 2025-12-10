package com.example.codegen.controller;

import com.example.codegen.api.ListsApi;

import com.example.codegen.model.ListInput;
import com.example.codegen.entity.ListEntity;

import com.example.codegen.model.ModelList;
import com.example.codegen.repository.ListRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ListsApiController implements ListsApi {

    private final ListRepository listRepository;

    public ListsApiController(ListRepository listRepository) {
        this.listRepository = listRepository;
    }

/*    @Override
    public ResponseEntity<ModelList> createList(String boardId, ListInput listInput) {

        // Map input to entity
        ListEntity entity = new ListEntity();
        entity.setBoardId(boardId);
        entity.setName(listInput.getName());
        entity.setPosition(listInput.getPosition());

        // Save to database
        ListEntity saved = listRepository.save(entity);

        // Map entity to OpenAPI model
        com.example.codegen.model.ModelList  model = new ModelList();
        model.setId(saved.getId());
        model.setBoardId(saved.getBoardId());
        model.setName(saved.getName());
        model.setPosition(saved.getPosition());

        return ResponseEntity.status(201).body(model);
    }*/

    /**
     * Example: if you want to implement GET lists by boardId
     */
    public ResponseEntity<List<ModelList>> getListsByBoard(String boardId) {
        List<ModelList> lists = listRepository.findByBoardId(boardId)
                .stream()
                .map(e -> {
                    ModelList l = new ModelList();
                    l.setId(e.getId());
                    l.setBoardId(e.getBoardId());
                    l.setName(e.getName());
                    l.setPosition(e.getPosition());
                    return l;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(lists);
    }
}
