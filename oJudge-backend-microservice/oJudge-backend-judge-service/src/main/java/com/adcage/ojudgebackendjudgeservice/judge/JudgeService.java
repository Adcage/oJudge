package com.adcage.ojudgebackendjudgeservice.judge;

import com.adcage.ojudgebackendmodel.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

@Service
public interface JudgeService {

    /**
     * 判题
     *
     * @param questionSubmitId
     * @return
     */
    QuestionSubmit doJudge(Long questionSubmitId);
}
