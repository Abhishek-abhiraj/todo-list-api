package com.Project.ToDoList.service;

import com.Project.ToDoList.dto.ToDoRequestDto;
import com.Project.ToDoList.dto.ToDoResponseDto;
import com.Project.ToDoList.entity.ToDo;
import com.Project.ToDoList.repository.ToDoRepository;
import com.Project.ToDoList.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ToDoServiceImpl implements ToDoService {

    private final ToDoRepository toDoRepository;

    @Override
    public ToDoResponseDto createTodo(ToDoRequestDto requestDto) {
        ToDo todo = new ToDo();
        todo.setTitle(requestDto.getTitle());
        todo.setDescription(requestDto.getDescription());
        todo.setCompleted(false);

        ToDo saved = toDoRepository.save(todo);
        return mapToResponseDto(saved);
    }

    @Override
    public List<ToDoResponseDto> getAllTodos() {
        return toDoRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ToDoResponseDto getTodoById(Long id) {
        ToDo todo = toDoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        return mapToResponseDto(todo);
    }

    @Override
    public ToDoResponseDto updateTodo(Long id, ToDoRequestDto requestDto) {
        ToDo todo = toDoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));

        todo.setTitle(requestDto.getTitle());
        todo.setDescription(requestDto.getDescription());

        ToDo updated = toDoRepository.save(todo);
        return mapToResponseDto(updated);
    }

    @Override
    public void deleteTodo(Long id) {
        if (!toDoRepository.existsById(id)) {
            throw new RuntimeException("Todo not found with id: " + id);
        }
        toDoRepository.deleteById(id);
    }

    private ToDoResponseDto mapToResponseDto(ToDo todo) {
        return new ToDoResponseDto(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted(),
                todo.getCreatedAt()
        );
    }
}
