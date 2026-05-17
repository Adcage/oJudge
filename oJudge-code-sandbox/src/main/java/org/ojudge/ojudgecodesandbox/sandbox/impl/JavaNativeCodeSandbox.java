package org.ojudge.ojudgecodesandbox.sandbox.impl;

import org.ojudge.ojudgecodesandbox.modal.ExecuteCodeRequest;
import org.ojudge.ojudgecodesandbox.modal.ExecuteCodeResponse;
import org.ojudge.ojudgecodesandbox.sandbox.template.JavaCodeSandboxTemplate;
import org.springframework.stereotype.Component;

/**
 * Java原生视线代码沙箱实现(直接服用模版方法)
 */
@Component
public class JavaNativeCodeSandbox extends JavaCodeSandboxTemplate {

    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        return super.executeCode(request);
    }
}
