package com.jincheng.quiz.controller;

import com.jincheng.quiz.dto.QuestionDto;
import com.jincheng.quiz.service.QuestionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController  // 告訴 Spring：這是「控制器」元件，負責處理 HTTP 請求
public class QuestionController {
    private final QuestionService questionService;

    public QuestionController(QuestionService service) {
        this.questionService = service;
    }

    // 瀏覽器訪問 GET /api/questions 時，就執行這個方法
    @GetMapping("/api/questions")
    public List<QuestionDto> getAllQuestions() {
        return questionService.getAllQuestions();
    }

}
