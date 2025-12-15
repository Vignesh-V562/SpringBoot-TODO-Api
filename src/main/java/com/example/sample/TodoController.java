package com.example.sample;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.models.Todo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    // Create Controller
    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        return new ResponseEntity<Todo>(todoService.createTodo(todo),HttpStatus.CREATED);
    }
    
    // Read Controllers - By Id and All
    @GetMapping("/{id}")
    ResponseEntity<Todo> getByID(@PathVariable Long id){
        try {
            Todo todo = todoService.getTodoById(id);
            return new ResponseEntity<Todo>(todo,HttpStatus.OK);
        }
        catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    ResponseEntity<List<Todo>> getTodos(){
        try {
            List<Todo> todos = todoService.getAllTodos();
            return new ResponseEntity<List<Todo>>(todos,HttpStatus.OK);
        }
        catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    // Update Controller
    @PutMapping
    ResponseEntity<Todo> updataTodo(@RequestBody Todo todo) {
        return new ResponseEntity<Todo>(todoService.updateTodo(todo),HttpStatus.OK);
    }

    // Delete Controllers - Both by Entity and by ID

    @DeleteMapping("/{id}")
    ResponseEntity<String> DeleteById(@PathVariable Long id){
        todoService.deleteTodoById(id);
        return ResponseEntity.ok("Sucessfully Deleted");
    } 

    @DeleteMapping
    ResponseEntity<String> Delete(@RequestBody Todo todo){
        todoService.deleteTodo(todo);
        return ResponseEntity.ok("Sucessfully Deleted");
    }
}