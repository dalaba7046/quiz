package com.jincheng.quiz.service;
import com.jincheng.quiz.dto.QuestionDto;
import com.jincheng.quiz.model.Question;
import com.jincheng.quiz.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service  // 告訴 Spring：這是「業務邏輯」元件
public class QuestionService {
    private final QuestionRepository questionRespository;

    // 建構子注入：Spring 會自動把 QuestionRepository 物件傳進來給我用
    public QuestionService(QuestionRepository questionRespository) {
        this.questionRespository  = questionRespository ;
    }

    // 取得所有題目（轉成不含答案的版本）
    public List<QuestionDto> getAllQuestions() {
        List<Question> questions = questionRespository.findAll();

        // 把每一題的「完整 Question」轉成「不含答案的 QuestionDto」
        List<QuestionDto> result = new ArrayList<>();
        for (Question q : questions) {
            QuestionDto dto = new QuestionDto(
                q.getId(), q.getCategory(), q.getDifficulty(), q.getStem(), q.getOptions()
            );
            result.add(dto);
        }
        return result;
    }
}