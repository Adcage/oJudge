package org.ojudge.ojudgecodesandbox.common;

import org.junit.jupiter.api.Test;

import java.io.File;

public class TestFile {

    @Test
    public void testFileParent() {
        File file = new File("E:\\Programme\\Code\\Project\\oJudge\\oJudge-code-sandbox\\src\\test\\java\\org\\ojudge\\ojudgecodesandbox\\common\\TestFile.java");
        if(file != null){
            System.out.println(file.getParent());
        }else {
            System.out.println("null");
        }
    }
}
