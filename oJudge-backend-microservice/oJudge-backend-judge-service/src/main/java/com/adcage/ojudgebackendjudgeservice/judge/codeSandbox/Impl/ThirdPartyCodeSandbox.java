package com.adcage.ojudgebackendjudgeservice.judge.codeSandbox.Impl;


import com.adcage.ojudgebackendjudgeservice.judge.codeSandbox.CodeSandbox;
import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeRequest;
import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeResponse;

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
