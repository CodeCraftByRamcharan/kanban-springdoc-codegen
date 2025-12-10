package com.example.codegen.config;


import com.example.codegen.entity.BoardEntity;
import com.example.codegen.entity.ListEntity;
import com.example.codegen.entity.CardEntity;
import com.example.codegen.repository.BoardRepository;
import com.example.codegen.repository.CardRepository;
import com.example.codegen.repository.ListRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final BoardRepository boardRepo;
    private final ListRepository listRepo;
    private final CardRepository cardRepo;

    public DataLoader(BoardRepository boardRepo, ListRepository listRepo, CardRepository cardRepo) {
        this.boardRepo = boardRepo;
        this.listRepo = listRepo;
        this.cardRepo = cardRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        // 1️⃣ Create a Board
        BoardEntity board = new BoardEntity();
        board.setName("Demo Board");
        board.setDescription("This is a demo Kanban board");
        BoardEntity savedBoard = boardRepo.save(board);

        // 2️⃣ Create Lists in the Board
        ListEntity todoList = new ListEntity();
        todoList.setBoardId(savedBoard.getId());
        todoList.setName("To Do");
        todoList.setPosition(1);
        todoList = listRepo.save(todoList);

        ListEntity inProgressList = new ListEntity();
        inProgressList.setBoardId(savedBoard.getId());
        inProgressList.setName("In Progress");
        inProgressList.setPosition(2);
        inProgressList = listRepo.save(inProgressList);

        ListEntity doneList = new ListEntity();
        doneList.setBoardId(savedBoard.getId());
        doneList.setName("Done");
        doneList.setPosition(3);
        doneList = listRepo.save(doneList);

        // 3️⃣ Create Cards in Lists
        CardEntity card1 = new CardEntity();
        card1.setListId(todoList.getId());
        card1.setTitle("Setup project");
        card1.setDescription("Initialize project repository");
        card1.setStatus("TODO");
        card1.setAssignee("Alice");
        cardRepo.save(card1);

        CardEntity card2 = new CardEntity();
        card2.setListId(inProgressList.getId());
        card2.setTitle("Develop API");
        card2.setDescription("Implement core endpoints");
        card2.setStatus("IN_PROGRESS");
        card2.setAssignee("Bob");
        cardRepo.save(card2);

        CardEntity card3 = new CardEntity();
        card3.setListId(doneList.getId());
        card3.setTitle("Write docs");
        card3.setDescription("Complete API documentation");
        card3.setStatus("DONE");
        card3.setAssignee("Carol");
        cardRepo.save(card3);

        System.out.println("✅ Sample Kanban data inserted into H2 database.");
    }
}
