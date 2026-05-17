package com.oJudge.judge.strategy;

import com.oJudge.judge.codeSandbox.modal.JudgeInfo;

/**
 * 判题策略模式
 */
public interface JudgeStrategy {
    /**
     * 执行判题
     * @param judgeContext
     * @return
     */

    JudgeInfo doJudge(JudgeContext judgeContext);

}
