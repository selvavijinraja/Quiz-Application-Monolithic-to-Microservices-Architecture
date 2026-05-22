package com.vijin.quizApp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijin.quizApp.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
