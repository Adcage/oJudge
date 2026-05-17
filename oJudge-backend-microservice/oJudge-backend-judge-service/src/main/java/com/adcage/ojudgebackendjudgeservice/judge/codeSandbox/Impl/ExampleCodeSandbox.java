package com.adcage.ojudgebackendjudgeservice.judge.codeSandbox.Impl;


import com.adcage.ojudgebackendjudgeservice.judge.codeSandbox.CodeSandbox;
import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeRequest;
import com.adcage.ojudgebackendmodel.codesandbox.ExecuteCodeResponse;
import com.adcage.ojudgebackendmodel.codesandbox.JudgeInfo;
import com.adcage.ojudgebackendmodel.enums.QuestionSubmiStatusEnum;

/**
 * 示例代码沙箱调用
 */
public class ExampleCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        JudgeInfo judgeInfo = new JudgeInfo();
        judgeInfo.setMessage("测试代码沙箱");
        judgeInfo.setMemory(100L);
        judgeInfo.setTime(100L);

        ExecuteCodeResponse response = ExecuteCodeResponse.builder()
                .inputList(request.getInputList())
                .message("设置代码成功")
                .status(QuestionSubmiStatusEnum.SUCCEED.getValue())
                .judgeInfo(judgeInfo)
                .build();
        return response;
    }
}
