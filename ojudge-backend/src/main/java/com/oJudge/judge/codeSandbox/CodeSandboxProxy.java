package com.oJudge.judge.codeSandbox;

import com.oJudge.judge.codeSandbox.modal.ExecuteCodeRequest;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
public class CodeSandboxProxy implements CodeSandbox {

    private final CodeSandbox codeSandbox;

    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        //使用String.valueOf()方法转换字符串,而不使用request.toString()方法,避免null值调用错误
        log.info("代码沙箱请求信息" + String.valueOf(request));
        ExecuteCodeResponse response = codeSandbox.executeCode(request);
        log.info("代码沙箱响应信息" + String.valueOf(response));
        return response;
    }
}
