package org.ojudge.ojudgecodesandbox.sandbox;


import org.ojudge.ojudgecodesandbox.modal.ExecuteCodeRequest;
import org.ojudge.ojudgecodesandbox.modal.ExecuteCodeResponse;

public interface CodeSandbox {

    ExecuteCodeResponse executeCode(ExecuteCodeRequest request);
}
