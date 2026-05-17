package com.oJudge.judge.codeSandbox.Impl;

import com.oJudge.judge.codeSandbox.CodeSandbox;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeRequest;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeResponse;

/**
 * 第三方代码沙箱
 */
public class ThirdPartyCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        System.out.println("ThirdPartyCodeSandbox");
        return null;
    }
}
