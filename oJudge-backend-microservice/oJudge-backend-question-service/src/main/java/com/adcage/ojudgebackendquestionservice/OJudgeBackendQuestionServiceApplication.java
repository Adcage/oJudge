package com.adcage.ojudgebackendquestionservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.adcage.ojudgebackendquestionservice.mapper")
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.adcage")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.adcage.ojudgebackendserviceclient.service" )
public class OJudgeBackendQuestionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OJudgeBackendQuestionServiceApplication.class, args);
    }

}
