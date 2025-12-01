package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.Todo;

@Repository
public interface TodoRepository extends JpaRepository<Todo,Long>{

}
