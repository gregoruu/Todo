package com.cosa.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.cosa.model.TodoModel;
import com.cosa.repo.IRepo;

@Service
public class ServiceClass implements IService{

	@Autowired
	private IRepo repo;
	
	@Override
	public ResponseEntity<TodoModel> addTodoModel(TodoModel model) {
		repo.save(model);
		return new ResponseEntity<TodoModel>(model,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<String> deleteTodoModel(Integer id) {
		repo.deleteById(id);
		return new ResponseEntity<String>("no-data",HttpStatus.NO_CONTENT);
	}

	@Override
	public ResponseEntity<String> update(Integer id,String msg) {
		Optional<TodoModel> model = repo.findById(id);
		if(model.isEmpty()) {
			return new ResponseEntity<String>("no-data",HttpStatus.NOT_FOUND);
		}
		TodoModel mod = model.get();
		mod.setDes(msg);
		repo.save(mod);
		return new ResponseEntity<String>("updated",HttpStatus.OK);
	}

	@Override
	public ResponseEntity<String> updateTitle(Integer id, String msg) {
		Optional<TodoModel> model = repo.findById(id);
		if(model.isEmpty()) {
			return new ResponseEntity<String>("no-data",HttpStatus.NOT_FOUND);
		}
		TodoModel mod = model.get();
		mod.setTitle(msg);
		repo.save(mod);
		return new ResponseEntity<String>("updated",HttpStatus.OK);
	}
	
}
