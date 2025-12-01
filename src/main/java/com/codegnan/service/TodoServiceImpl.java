package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.model.Todo;
import com.codegnan.repository.TodoRepository;
@Service
public class TodoServiceImpl implements TodoServive {

    @Autowired
    private TodoRepository repo;

    @Override
    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    @Override
    public Todo getTodoById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    @Override
    public Todo addTodo(Todo todo) {
        return repo.save(todo);
    }

    @Override
    public Todo editTodo(Long id, Todo todo) {
        Todo td = getTodoById(id);
        td.setTitle(todo.getTitle());
        td.setDescription(todo.getDescription());   // FIXED
        td.setCompleted(todo.getCompleted());
        return repo.save(td);                      // FIXED
    }

    @Override
    public void deleteTodo(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Todo toggleStatus(Long id) {
        Todo td = getTodoById(id);
        td.setCompleted(!td.getCompleted());
        return repo.save(td);
    }
}
