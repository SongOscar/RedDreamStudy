package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_quiz")
public class RedQuiz {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String answer;
    private String category;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
}
