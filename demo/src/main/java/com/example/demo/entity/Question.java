package com.example.demo.entity;

import com.example.demo.model.enums.QuestionType;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    private Long id;

    private QuestionType type;

    private String promptText;

    private String imageUrl;

    private int position;

    private Lesson lesson;
}
