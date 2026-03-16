package com.br.iancaPlacimo.todoList.repository;

import com.br.iancaPlacimo.todoList.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {
}
