package com.example.sample.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Todo {
    
    @Id
    @GeneratedValue
    Long Id;

    String title;
    String description;
    Boolean isCompleted;

}