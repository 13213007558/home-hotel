package com.qiao.dto.request;

/**
 * Created by wangLinLin on 2017/11/20.
 */
public class ReqChangePasswordDto {

    private Long userId;
    private String oldPassword;
    private String newPassword;

    public Long getUserId() {
        return userId;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }
}
