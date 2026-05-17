package org.ojudge.ojudgecodesandbox.security;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.util.List;

public class TestSecurityManager {
    public static void main(String[] args) {
        System.setSecurityManager(new MySecurityManager());

        List<String> strings = FileUtil.readLines(new File("E:\\Programme\\Code\\Project\\oJudge\\oJudge-code-sandbox\\src\\main\\resources\\application.yml"), "utf-8");

        System.out.println(strings);
    }
}
