package com.oJudge.utils;

import com.oJudge.config.CosClientConfig;
import com.oJudge.manager.CosManager;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@SpringBootTest
public class TestCOS {

    @Value("${cos.client.accessKey}")
    private String accessKey;
    @Value("${cos.client.secretKey}")
    private String secretKey;
    @Value("${cos.client.region}")
    private String region;
    @Value("${cos.client.bucket}")
    private String bucketName;

    @Value("${codesandbox.type}")
    private String type;

    private COSClient cosClient;
    @Autowired
    private CosManager cosManager;

    @PostConstruct
    public void init() {
        // 在这里初始化 COSClient，确保属性已经注入完成
        cosClient = new CosClientConfig().cosClient(accessKey, secretKey, region);
    }

    @Test
    public void testValue() {
        System.out.println(accessKey);
        System.out.println(type);
    }


    @Test
    public void test() {
        List<Bucket> buckets = cosClient.listBuckets();
        for (Bucket bucket : buckets) {
            Logger.info(bucket.getName());
        }
    }

    @Test
    public void testGet() throws IOException {
        // Bucket的命名格式为 BucketName-APPID ，此处填写的存储桶名称必须为此格式
        String key = "1_124041219697992.jpg";
        // 方法1 获取下载输入流
        GetObjectRequest getObjectRequest = new GetObjectRequest(bucketName, key);
        // 限流使用的单位是 bit/s, 这里设置下载带宽限制为10MB/s
        getObjectRequest.setTrafficLimit(80 * 1024 * 1024);
        COSObject cosObject = cosClient.getObject(getObjectRequest);
        COSObjectInputStream cosObjectInput = cosObject.getObjectContent();
        // 下载对象的 CRC64
        String crc64Ecma = cosObject.getObjectMetadata().getCrc64Ecma();
        // 关闭输入流
        cosObjectInput.close();
        // 方法2 下载文件到本地
        String outputFilePath = "E:\\Programme\\Code\\Project\\oJudge\\ojudge-backend\\src\\test\\java\\com\\oJudge\\utils\\testDownload.jpg";
        File downFile = new File(outputFilePath);
        getObjectRequest = new GetObjectRequest(bucketName, key);
        ObjectMetadata downObjectMeta = cosClient.getObject(getObjectRequest, downFile);
    }

    @Test
    public void testPutObject() throws IOException {
        String key = UUID.randomUUID().toString() + ".mp4";
        String localFilePath = "E:\\录屏\\3.mp4";
        cosManager.putObject(key, localFilePath);
    }
}
