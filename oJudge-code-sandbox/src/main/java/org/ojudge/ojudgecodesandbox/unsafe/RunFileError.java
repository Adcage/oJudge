package org.ojudge.ojudgecodesandbox.unsafe;


import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

/**
 * 运行其他程序
 */
public class RunFileError {
    public static void main(String[] args) throws IOException, InterruptedException {
        String userDir = System.getProperty("user.dir");
        String filePath = userDir + File.separator + "src/main/resources/木马程序.bat";
        Process process = Runtime.getRuntime().exec(filePath);
        process.waitFor();
        BufferedReader reader = new BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
        String compileOutputLine;
        while ((compileOutputLine = reader.readLine()) != null) {
            System.out.println(compileOutputLine);
        }
        System.out.println("执行异常程序成功");
    }
}
