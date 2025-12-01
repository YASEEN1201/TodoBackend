package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Todo;

public interface TodoServive {
	List<Todo> getAllTodos();
	Todo getTodoById(Long id);
	public Todo addTodo(Todo todo);
	Todo editTodo(Long id,Todo todo);
	void deleteTodo(Long id);
	public Todo toggleStatus(Long id);
	
	
	

}
