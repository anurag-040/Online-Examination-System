package com.anurag.examination_system.examination_system.dto.ProgrammingQuestion;

import com.anurag.examination_system.examination_system.dto.Question.QuestionRequestDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgrammingQuestionRequestDTO {
    private QuestionRequestDTO question;
    private String referenceAnswer;
}
