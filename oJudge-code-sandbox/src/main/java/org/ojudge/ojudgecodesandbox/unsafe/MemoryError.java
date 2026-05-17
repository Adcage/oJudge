package org.ojudge.ojudgecodesandbox.unsafe;

import java.util.ArrayList;
import java.util.List;

/**
 * 无限占用空间,浪费系统内存
 */
public class MemoryError {
    public static void main(String[] args) {
        //不定义对象或者简单的常量,因为JVM会自动回收
        List<byte[]> bytes = new ArrayList<>();
        while (true) {
            bytes.add(new byte[10000]);
        }
    }
}
