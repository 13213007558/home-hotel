package com.qiao.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QrConfig {

    public static final String QR_CONTENT = "https://39.105.166.242:443/?#/queryMain?y={id1}&n={id2}&t=1";

    @Bean
    public QrCodeConfig qrCodeConfig(){
        QrCodeConfig qrCodeConfig = new QrCodeConfig();
        qrCodeConfig.setFont(QrConfig.class.getResourceAsStream("/static/font/car.ttf"));
//        qrCodeConfig.setLogoFile(QrConfig.class.getResourceAsStream("/static/image/logo.png"));
        return qrCodeConfig;
    }

}
