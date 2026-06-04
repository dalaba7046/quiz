package com.jincheng.quiz.repository;

import com.fasterxml.jackson.databind.ObjectMapper; // 用於解析 JSON 文件
import com.jincheng.quiz.model.Question; // 導入 Question class
import org.springframework.core.io.ClassPathResource; // 用於讀取 classpath 中的資源
import org.springframework.stereotype.Repository; // 標註這是一個 Repository 類別

import java.io.InputStream; // 用於處理輸入流
import java.util.ArrayList; // 用於創建 ArrayList
import java.util.List; // 用於使用 List 接口

@Repository // 告訴 Spring：這是一個「資料存取元件」，啟動時請幫我建立它
public class QuestionRepository {
    
    private final List<Question> questions = new ArrayList<>(); // 宣告用來存放所有題目的 List

    // 建構子：Spring 建立這個物件時會自動執行，順便把題庫載入
    public QuestionRepository() {
        loadQuestions(); // 在建構子裡呼叫 loadQuestions() 方法，讓它在物件建立時就讀取題目資料
    }

    private void loadQuestions() {
        try{
            // 1. 打開 resources 資料夾裡的 questions.json
            InputStream is  = new ClassPathResource("questions.json").getInputStream(); // 用 ClassPathResource 來讀取位於 resources 資料夾中的 questions.json 文件，並取得它的輸入流（InputStream）
            // 2. 用 Jackson（Spring 內建的 JSON 工具）把 JSON 轉成 Question 陣列
            ObjectMapper mapper = new ObjectMapper(); // 創建一個 ObjectMapper 物件，這是 Jackson 用來處理 JSON 的主要工具
            Question[] loaded = mapper.readValue(is, Question[].class); // 使用 ObjectMapper 的 readValue 方法，將輸入流中的 JSON 內容解析成一個 Question 類型的陣列
            is.close(); // 讀取完成後關閉輸入流，釋放資源

            // 3. 一題一題加進清單
            for (Question q:loaded){
                questions.add(q); // 將每一個解析出來的 Question 物件加入到我們的 questions List 中
            }
            System.out.println("[QuizApp] 題庫載入完成，共 " + questions.size() + " 題"); // 印出載入完成的訊息，告訴使用者總共載入了多少題

        } catch (Exception e) {
            throw new IllegalStateException("題庫載入失敗：" + e.getMessage(), e); // 如果讀取過程中發生任何錯誤，就丟出一個新的 IllegalStateException，並附上原始錯誤訊息     
        }
    }
    public List<Question> findAll() {
        return new ArrayList<>(questions); // 回傳一個新的 List，裡面是目前所有的題目（這樣外部就不能直接修改我們內部的 questions List）
    }
}
