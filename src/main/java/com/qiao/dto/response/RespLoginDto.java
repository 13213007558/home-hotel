package com.qiao.dto.response;


import com.qiao.model.HotelUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * qiao
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RespLoginDto {
    private Long hotelUserId;//宾馆管理员id
    private String username;  //登录号

    private String cnName;
    private String phone; //手机号
    private String email;
    private String icon;
    private Boolean statusCode;  //状态码：1=正常，0=禁止登录
    private Boolean isDelete;//是否删除

    private String accessToken;


}
