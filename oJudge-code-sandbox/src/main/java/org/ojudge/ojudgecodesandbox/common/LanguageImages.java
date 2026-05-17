package org.ojudge.ojudgecodesandbox.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 语言镜像枚举,存储是否服务器启动时候需要的镜像,服务器启动的时候扫描需要的镜像
 */
@AllArgsConstructor
@Getter
public enum LanguageImages {
    JAVA("java","openjdk:8-alpine", true),
    CPP("c++", "gcc:12-alpine",false),
    PYTHON("python", "",false),
    JAVASCRIPT("javascript", "",false),
    GO("golang:1.17", "",false),
    C("C", "",false);

    /**
     * 语言
     */
    private final String language;

    /**
     * 镜像名称
     */
    private final String image;

    /**
     * 是否需要该,便于开发的时候选择启动镜像
     */
    private final boolean isNeed;


}
