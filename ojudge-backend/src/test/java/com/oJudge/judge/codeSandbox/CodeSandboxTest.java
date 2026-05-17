package com.oJudge.judge.codeSandbox;

import cn.hutool.json.JSONUtil;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeRequest;
import com.oJudge.judge.codeSandbox.modal.ExecuteCodeResponse;
import com.oJudge.model.dto.question.JudgeCase;
import com.oJudge.model.entity.Question;
import com.oJudge.model.enums.QuestionSubmitLanguageEnum;
import com.oJudge.service.QuestionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootTest
class CodeSandboxTest {

    @Value("${codesandbox.type}")
    private String type;
    @Autowired
    private QuestionService questionService;

    @Test
    void executeCode() {
        String type = "thirdParty";
        CodeSandbox codeSandbox = CodeSandBoxFactory.newInstance(type);
        ExecuteCodeRequest codeRequest = ExecuteCodeRequest.builder()
                .code("public class Test {}")
                .language(QuestionSubmitLanguageEnum.JAVA.getValue())
                .inputList(Arrays.asList("1 2", "3 4"))
                .build();
        CodeSandboxProxy codeSandboxProxy = new CodeSandboxProxy(codeSandbox);
        ExecuteCodeResponse response = codeSandboxProxy.executeCode(codeRequest);
    }


    @Test
    void executeCodeByValue() {
        CodeSandbox codeSandbox = CodeSandBoxFactory.newInstance(type);
        ExecuteCodeRequest codeRequest = ExecuteCodeRequest.builder()
                .code("public class Test {}")
                .language(QuestionSubmitLanguageEnum.JAVA.getValue())
                .inputList(Arrays.asList("1 2", "3 4"))
                .build();
        System.out.println(codeRequest);
        codeSandbox.executeCode(new ExecuteCodeRequest());

    }
    @Test
    void executeCodeByProxy() {
        CodeSandbox codeSandbox = CodeSandBoxFactory.newInstance(type);
        Question question = questionService.getById(1L);
        String judgeCaseStr = question.getJudgeCase();
        List<JudgeCase> judgeCaseList = JSONUtil.toList(judgeCaseStr, JudgeCase.class);
        List<String> inputList = judgeCaseList.stream().map(JudgeCase::getInput).collect(Collectors.toList());
        ExecuteCodeRequest codeRequest = ExecuteCodeRequest.builder()
                .code("public class Main {\n" +
                        "    public static void main(String[] args) {\n" +
                        "        int a = Integer.parseInt(args[0]);\n" +
                        "        int b = Integer.parseInt(args[1]);\n" +
                        "        System.out.println(\"结果\" + (a + b));\n" +
                        "    }\n" +
                        "}\n")
                .language(QuestionSubmitLanguageEnum.JAVA.getValue())
                .inputList(inputList)
                .build();
        ExecuteCodeResponse response = codeSandbox.executeCode(codeRequest);
        System.out.println(response);
    }
}