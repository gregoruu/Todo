package com.cosa.repo;


import com.cosa.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cosa.model.TodoModel;

import java.util.List;

@Repository
public interface IRepo extends JpaRepository<TodoModel, Integer>{
    List<TodoModel> findByUser(UserModel user);
}
