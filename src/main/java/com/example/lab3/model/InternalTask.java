package com.example.lab3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@PrimaryKeyJoinColumn(name = "id")
@Getter
@Setter
@NoArgsConstructor
public class InternalTask extends Task {

    public InternalTask(String title, LocalDate dueDate, boolean status) {
        super(title, dueDate, status);
    }
}

