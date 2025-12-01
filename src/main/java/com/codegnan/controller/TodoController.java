package com.codegnan.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.Todo;
import com.codegnan.service.TodoServive;
//@CrossOrigin(origins = "http://localhost:5173")   // <<--- CORS FIX
@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/todos")
public class TodoController {
//	@Autowired
//	private TodoServive service;
	
	private final TodoServive todoservice;
	
	public TodoController(TodoServive todoservice) {
		this.todoservice=todoservice;
	}
	
	@GetMapping
	public List<Todo> getAll(){
		return todoservice.getAllTodos();
	}
	@GetMapping("/{id}")
	public Todo getTodoById(@PathVariable Long id) {
		return todoservice.getTodoById(id);
	}
	
	@PostMapping
	public Todo addTodo(@RequestBody Todo todo) {
		return todoservice.addTodo(todo);
	}
	@PutMapping("/{id}")
	public Todo editTodo(@PathVariable Long id, @RequestBody Todo todo) {
		return todoservice.editTodo(id, todo);
	}
	
	@DeleteMapping("/{id}")
	public void deleteTodo(@PathVariable Long id) {
		todoservice.deleteTodo(id);
	}
	@PatchMapping("/{id}/toggle")
	public Todo toggleTodo(@PathVariable Long id) {
		return todoservice.toggleStatus(id);
	}
	
	

}
