package com.adcage.ojudgebackendjudgeservice.judge;

import com.adcage.ojudgebackendjudgeservice.judge.strategy.DefaultJudgeStrategy;
import com.adcage.ojudgebackendjudgeservice.judge.strategy.JavaJudgeStrategy;
import com.adcage.ojudgebackendjudgeservice.judge.strategy.JudgeContext;
import com.adcage.ojudgebackendjudgeservice.judge.strategy.JudgeStrategy;
import com.adcage.ojudgebackendmodel.codesandbox.JudgeInfo;
import com.adcage.ojudgebackendmodel.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

/**
 * 判题管理器
 */
@Service
public class JudgeManager {


    /**
     * 执行判题
     *
     * @param judgeContext
     * @return
     */

    public JudgeInfo doJudge(JudgeContext judgeContext) {
        QuestionSubmit questionSubmit = judgeContext.getQuestionSubmit();
        String language = questionSubmit.getLanguage();
        JudgeStrategy judgeStrategy = new DefaultJudgeStrategy();
        //匹配多个策略的
        switch (language) {
            case "java":
                judgeStrategy = new JavaJudgeStrategy();
                break;
        }
        return judgeStrategy.doJudge(judgeContext);
    }
}
