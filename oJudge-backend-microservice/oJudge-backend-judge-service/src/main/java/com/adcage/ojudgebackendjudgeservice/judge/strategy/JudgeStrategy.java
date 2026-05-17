package com.adcage.ojudgebackendjudgeservice.judge.strategy;


import com.adcage.ojudgebackendmodel.codesandbox.JudgeInfo;

/**
 * 判题策略模式
 */
public interface JudgeStrategy {
    /**
     * 执行判题
     *
     * @param judgeContext
     * @return
     */

    JudgeInfo doJudge(JudgeContext judgeContext);

}
