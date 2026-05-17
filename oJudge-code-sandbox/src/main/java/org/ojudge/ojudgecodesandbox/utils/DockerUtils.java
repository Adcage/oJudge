package org.ojudge.ojudgecodesandbox.utils;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.PullImageCmd;
import com.github.dockerjava.api.command.PullImageResultCallback;
import com.github.dockerjava.api.model.PullResponseItem;
import com.github.dockerjava.core.DockerClientBuilder;
import lombok.extern.slf4j.Slf4j;

/**
 * Docker的工具类
 */
@Slf4j
public class DockerUtils {

    //获取默认的DockerClient
    private static final DockerClient dockerClient = DockerClientBuilder.getInstance().build();


    /**
     * 判断镜像是否存在
     *
     * @param imageName
     * @return
     */
    public static boolean imageExist(String imageName) {
        return false;
    }

    /**
     * 拉取Docker镜像,该方法不会拉取已经存在的镜像
     *
     * @param imageName
     * @return
     */
    public static String pullImage(String imageName) {
        if (imageExist(imageName)) {

        }
        PullImageCmd pullImageCmd = dockerClient.pullImageCmd(imageName);
        PullImageResultCallback callback = new PullImageResultCallback() {
            @Override
            public void onNext(PullResponseItem item) {
                System.out.println("下载镜像：" + item.getStatus());
                super.onNext(item);
            }
        };
        try {
            pullImageCmd.exec(callback).awaitCompletion();
        } catch (InterruptedException e) {
            log.error("拉取镜像失败");
            return null;
        }
        log.info("下载镜像:{}", imageName);
        //TODO
        return imageName;
    }

    /**
     * 强制拉取Docker镜像
     *
     * @param imageName
     * @return
     */
    public static String pullImageWithForce(String imageName) {
        //TODO
        return null;
    }

}
