package com.br.iancaPlacimo.todoList.controller;

import com.br.iancaPlacimo.todoList.entity.Todo;
import com.br.iancaPlacimo.todoList.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private TodoService todoservice;

    public TodoController(TodoService todoservice) {
        this.todoservice = todoservice;
    }

    @PostMapping
    List<Todo> create(@RequestBody Todo todo){
        return todoservice.create(todo);
    };

    @GetMapping
    List<Todo> list(){
        return todoservice.list();
    };

    @PutMapping("{id}")
    List<Todo> update ( @RequestBody Todo todo){
        return todoservice.update(todo);
    };

    @DeleteMapping("{id}")
    List<Todo> delete(@PathVariable Long id){
       return todoservice.delete(id);
    };

}
