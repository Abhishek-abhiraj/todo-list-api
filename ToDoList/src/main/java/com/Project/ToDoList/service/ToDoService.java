package com.Project.ToDoList.service;

import com.Project.ToDoList.dto.ToDoRequestDto;
import com.Project.ToDoList.dto.ToDoResponseDto;

import java.util.List;

public interface ToDoService {
    ToDoResponseDto createTodo(ToDoRequestDto requestDto);
    List<ToDoResponseDto> getAllTodos();
    ToDoResponseDto getTodoById(Long id);
    ToDoResponseDto updateTodo(Long id, ToDoRequestDto requestDto);
    void deleteTodo(Long id);
}
