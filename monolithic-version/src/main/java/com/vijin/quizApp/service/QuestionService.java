package com.vijin.quizApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.vijin.quizApp.dao.QuestionDao;
import com.vijin.quizApp.model.Question;

@Service
public class QuestionService {
	@Autowired
	QuestionDao questiondao;
	public ResponseEntity<List<Question>> getAllQuestions() {
		try {
			return new ResponseEntity<>(questiondao.findAll(), HttpStatus.OK);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		
	}
	public ResponseEntity<List<Question>> getByCategory(String category) {
		try {
			return new ResponseEntity<>(questiondao.findByCategory(category), HttpStatus.OK);			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		
	}
	public ResponseEntity<String> addQuestion(Question question) {
		questiondao.save(question);
		return new ResponseEntity<>("Success",HttpStatus.CREATED);
	}
	public ResponseEntity<String> deleteQuestion(int id) {
		questiondao.deleteById(id);
		return new ResponseEntity<>("Deleted",HttpStatus.OK);
		
	}
	
}
