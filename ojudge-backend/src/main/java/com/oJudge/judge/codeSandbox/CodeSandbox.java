package com.oJudge.judge.codeSandbox;

import com.oJudge.judge.codeSandbox.modal.ExecuteCodeRequest;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeResponse;

public interface CodeSandbox {

    ExecuteCodeResponse executeCode(ExecuteCodeRequest request);
}
