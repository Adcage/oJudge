package org.ojudge.ojudgecodesandbox.common;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.ExecCreateCmdResponse;
import com.github.dockerjava.core.DockerClientBuilder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.ojudge.ojudgecodesandbox.docker.DockerDemo;

public class TestDockerJava {
    private final DockerClient dockerClient = DockerClientBuilder.getInstance().build();
    private final String image = "openjdk:8-alpine";


    @Test
    public void testExecCmd() {
        String[] cmdArray = new String[]{};
        ExecCreateCmdResponse execCreateCmdResponse = dockerClient.execCreateCmd("182485823a65")
                .withCmd(cmdArray)
                .exec();

    }
}
