package com.example.codegen.controller;

import com.example.codegen.api.CardsApi;
import com.example.codegen.entity.CardEntity;
import com.example.codegen.model.Card;
import com.example.codegen.model.CardInput;
import com.example.codegen.repository.CardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardsApiController implements CardsApi {

    private final CardRepository repo;

    public CardsApiController(CardRepository repo) {
        this.repo = repo;
    }

/*    @Override
    public ResponseEntity<Card> createCard(String listId, CardInput input) {

        CardEntity entity = new CardEntity();
        entity.setListId(listId);
        entity.setTitle(input.getTitle());
        entity.setDescription(input.getDescription());
        entity.setAssignee(input.getAssignee());
        entity.setStatus("TODO");

        CardEntity saved = repo.save(entity);

        Card model = new Card();
        model.setId(saved.getId());
        model.setListId(listId);
        model.setTitle(saved.getTitle());
        model.setDescription(saved.getDescription());
        model.setAssignee(saved.getAssignee());
        model.setStatus(Card.StatusEnum.TODO);

        return ResponseEntity.status(201).body(model);
    }*/

    @Override
    public ResponseEntity<Card> getCard(String cardId) {
        return repo.findById(cardId)
                .map(e -> {
                    Card c = new Card();
                    c.setId(e.getId());
                    c.setListId(e.getListId());
                    c.setTitle(e.getTitle());
                    c.setDescription(e.getDescription());
                    c.setAssignee(e.getAssignee());
                    c.setStatus(Card.StatusEnum.valueOf(e.getStatus()));
                    return ResponseEntity.ok(c);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
