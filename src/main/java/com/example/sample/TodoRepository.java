package com.example.sample;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sample.models.Todo;

public interface TodoRepository extends JpaRepository<Todo,Long>{
}