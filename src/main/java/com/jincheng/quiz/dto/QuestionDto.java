package com.jincheng.quiz.dto;

import java.util.List;

// 出題用的 DTO：故意不放 answerIndex 和 explanation，答案就不會外洩
public class QuestionDto {

    private Long id;
    private String category;
    private String difficulty;
    private String stem;
    private List<String> options;

    // 建構子：建立這個 DTO 時，把這 5 個值傳進來
    public QuestionDto(Long id, String category, String difficulty, String stem, List<String> options) {
        this.id = id;
        this.category = category;
        this.difficulty = difficulty;
        this.stem = stem;
        this.options = options;
    }

    // getter：Jackson 把它轉成 JSON 時會用到（注意：沒有 answerIndex 的 getter）
    public Long getId() { return id; }
    public String getCategory() { return category; }
    public String getDifficulty() { return difficulty; }
    public String getStem() { return stem; }
    public List<String> getOptions() { return options; }
}