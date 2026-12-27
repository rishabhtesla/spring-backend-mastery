package com.rishabh.springmastery.web;

import com.rishabh.springmastery.application.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Thin HTTP adapter: translate transport data and delegate use cases to TaskService. */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    /** Maps a validated create request to the application use case and HTTP response. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody CreateTaskRequest request) {
        return TaskResponse.from(service.create(request.title(), request.topic(), request.priority()));
    }

    /** Lists tasks without exposing persistence entities as the HTTP contract. */
    @GetMapping
    public List<TaskResponse> list() {
        return service.list().stream().map(TaskResponse::from).toList();
    }

    /** Applies the idempotent completion transition to one task. */
    @PostMapping("/{id}/complete")
    public TaskResponse complete(@PathVariable Long id) {
        return TaskResponse.from(service.complete(id));
    }
}
