package com.qiao.dto;


import java.io.Serializable;

public class SmsDTO implements Serializable {

    /**
     * 接收短信手机号
     */
    private String phone;
    /**
     * 短信内容
     */
    private String content;

    /**
     * 请求来源(java : (服务注册名称) spring.application.name , PHP: php)
     */
    private String sendFrom;

    public SmsDTO() {
    }

    public SmsDTO(String phone, String content, String sendFrom) {
        this.phone = phone;
        this.content = content;
        this.sendFrom = sendFrom;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSendFrom() {
        return sendFrom;
    }

    public void setSendFrom(String sendFrom) {
        this.sendFrom = sendFrom;
    }
}