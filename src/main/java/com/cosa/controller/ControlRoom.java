package com.cosa.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cosa.model.TodoModel;
import com.cosa.service.IService;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api")
public class ControlRoom {
	
	@GetMapping("/swagger")
	public void swaggerRedirect(HttpServletResponse res) throws IOException {
		res.sendRedirect("/swagger-ui.html");
	}
	
	@GetMapping("/test")
	public String testMethod(){
		return "application is running :)";
	}
	
	@Autowired
	private IService service;
	
	@PostMapping("/post")
	public ResponseEntity<TodoModel> postMethod(@RequestBody TodoModel entity) {
		return service.addTodoModel(entity);
	}
	
	@PatchMapping("/update-desc/{id}")
	public ResponseEntity<String> patchMethod(@RequestParam Integer id , @RequestBody String msg) {
		return service.update(id, msg);
	}
	@PatchMapping("/update-title/{id}")
	public ResponseEntity<String> patchMethodForTitle(@RequestParam Integer id , @RequestBody String msg) {
		return service.updateTitle(id, msg);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteMethod(@RequestParam Integer id) {
		return service.deleteTodoModel(id);
	}
	
}
