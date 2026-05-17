package com.oJudge.judge;

import com.oJudge.model.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

@Service
public interface JudgeService {

    /**
     * 判题
     * @param questionSubmitId
     * @return
     */
    QuestionSubmit doJudge(Long questionSubmitId);
}
