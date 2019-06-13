package com.qiao.config;

import com.qiniu.util.Auth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QiniuConfig {

    public static final Logger logger = LoggerFactory.getLogger(QiniuConfig.class);

    @Value("${qiniu.accessKey}")
    private String accessKey;

    @Value("${qiniu.secretKey}")
    private String secretKey;

    public String getUpToken(String bucket) {
        Auth auth = Auth.create(accessKey, secretKey);
        String upToken = null;
        try {
            upToken = auth.uploadToken(bucket);
            return upToken;
        } catch (Exception e) {
            logger.error("申请七牛对象存储上传token失败，错误信息：{}", e.getMessage());
            throw e;
        }
    }

}
