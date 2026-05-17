package com.adcage.ojudgebackendmodel.codesandbox;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExecuteCodeResponse {

    /**
     * 输入
     */
    private List<String> inputList;

    /**
     * 输出
     */
    private List<String> outputList;

    /**
     * 返回信息
     */
    private String message;

    /**
     * 执行状态
     */
    private Integer status;

    /**
     * 题目判题结果信息
     */
    private JudgeInfo judgeInfo;
}
