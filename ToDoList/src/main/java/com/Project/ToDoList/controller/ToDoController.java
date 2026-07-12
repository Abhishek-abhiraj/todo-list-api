package com.Project.ToDoList.controller;

import com.Project.ToDoList.dto.ToDoRequestDto;
import com.Project.ToDoList.dto.ToDoResponseDto;
import com.Project.ToDoList.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class ToDoController {

    private final ToDoService toDoService;

    @PostMapping
    public ResponseEntity<ToDoResponseDto> createTodo(@RequestBody ToDoRequestDto requestDto) {
        ToDoResponseDto response = toDoService.createTodo(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ToDoResponseDto>> getAllTodos() {
        List<ToDoResponseDto> todos = toDoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToDoResponseDto> getTodoById(@PathVariable Long id) {
        ToDoResponseDto todo = toDoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToDoResponseDto> updateTodo(
            @PathVariable Long id,
            @RequestBody ToDoRequestDto requestDto) {
        ToDoResponseDto updated = toDoService.updateTodo(id, requestDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        toDoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
