package com.qiao.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.qiao.util.HttpUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class SubmailSmsService {
    private final static Logger LOGGER = LoggerFactory.getLogger(SubmailSmsService.class);
    @Value("${com.ybyc.sms.submail.send.url}")
    private String sendUrl;
    @Value("${com.ybyc.sms.submail.appid}")
    private String appid;
    @Value("${com.ybyc.sms.submail.signature}")
    private String signature;


    public Boolean send(String smsPhone, String smsContent) {
        try {

            Map<String,String> params = new HashMap();

            params.put("appid", appid);
            params.put("to", smsPhone);
            params.put("content", smsContent);
            params.put("signature", signature);
            String j = HttpUtils.writePost(sendUrl, JSONObject.toJSONString(params), "UTF-8", true);
            JSONObject json = JSON.parseObject(j);
            if("success".equals(json.get("status"))){
                LOGGER.info("Submail短信：【{}】, 返回值：【{}】，成功", JSONObject.toJSONString(params),j);
                return true;
            }else{

                LOGGER.error("Submail短信：【{}】，，失败，原因：【返回值：{}】",
                        JSONObject.toJSONString(params),j);
                return false;

            }
        } catch (Exception e) {
            LOGGER.error("Submail短信：手机号：【{}】，内容：【 {}】，异常，原因：【{}】",
                    smsPhone, smsContent, e.getMessage());
            return false;
        }

    }
}
