package com.adcage.ojudgebackendjudgeservice.judge.codeSandbox;

import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeRequest;
import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeResponse;

public interface CodeSandbox {

    ExecuteCodeResponse executeCode(ExecuteCodeRequest request);
}
