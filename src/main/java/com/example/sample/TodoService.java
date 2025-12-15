package com.example.sample;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sample.models.Todo;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    // Create Service
    public Todo createTodo(Todo todo){
        return todoRepository.save(todo);
    }

    // Read Sevice by using Id
    public Todo getTodoById(Long id){
        return todoRepository.getReferenceById(id);
    }

    // Read Service -- Returns all the Todo
    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    // Update Service
    public Todo updateTodo(Todo todo){
        return todoRepository.save(todo);
    }
    
    // Delete Service By Id
    public void deleteTodoById(Long id){
        todoRepository.delete(getTodoById(id));
    }

    // Delete Service By using Entity.
    public void deleteTodo(Todo todo){
        todoRepository.delete(todo);
    }
}
