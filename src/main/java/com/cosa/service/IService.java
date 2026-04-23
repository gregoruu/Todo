package com.cosa.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.cosa.model.TodoModel;


public interface IService {
	
	public  ResponseEntity<TodoModel> addTodoModel(TodoModel model);
	
	public  ResponseEntity<String> deleteTodoModel(Integer id);
	
	public ResponseEntity<String> update(Integer id, String msg);

	public ResponseEntity<String> updateTitle(Integer id, String msg);
	
}
