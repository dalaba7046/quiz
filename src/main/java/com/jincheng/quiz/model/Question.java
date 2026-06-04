package com.jincheng.quiz.model;

import java.util.List;

public class Question {

    private Long id;
    private String category;
    private String difficulty;
    private String stem;
    private List<String> options;
    private int answerIndex;
    private String explanation;
    public Long getId() {
        return id;
    }
    public String getCategory() {
        return category;
    }
    public String getDifficulty() {
        return difficulty;
    }
    public String getStem() {
        return stem;
    }
    public List<String> getOptions() {
        return options;
    }
    public int getAnswerIndex() {
        return answerIndex;
    }
    public String getExplanation() {
        return explanation;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    public void setStem(String stem) {
        this.stem = stem;
    }
    public void setOptions(List<String> options) {
        this.options = options;
    }
    public void setAnswerIndex(int answerIndex) {
        this.answerIndex = answerIndex;
    }
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

}