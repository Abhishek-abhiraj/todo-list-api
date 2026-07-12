package com.Project.ToDoList.repository;
import com.Project.ToDoList.entity.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<ToDo , Long> {

}
