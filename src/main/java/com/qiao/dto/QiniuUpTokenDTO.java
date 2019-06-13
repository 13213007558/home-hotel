package com.qiao.dto;

public class QiniuUpTokenDTO {

    //上传token
    private String token;

    public QiniuUpTokenDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
