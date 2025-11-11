package com.spractice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {

    @GetMapping
    public List<Task> getTasks() {
        return List.of(
                new Task(1, "Clean", "Clean my room."),
                new Task(2, "Wash dishes", "Wash the dishes."),
                new Task(3, "Cook", "Cook lunch."),
                new Task(4, "Feed babies", "Feed babies.")
        );
    }

    @PostMapping
    public void storeTask() {

    }
}
