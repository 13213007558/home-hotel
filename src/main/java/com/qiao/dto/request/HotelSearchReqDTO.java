package com.qiao.dto.request;

import lombok.Data;

import java.io.Serializable;

/**
 * @author zgj
 * @date 2018-03-20 11:38
 * @desc 优惠券搜索请求实体
 */
@Data
public class HotelSearchReqDTO implements Serializable {
    private Long hotelId;//宾馆id 自增id
//    private String hotelName; //宾馆名称
    private Long hotelUserId; //宾馆管理员id
//    private String adress;  //宾馆地址
//    private String icon;  //宾馆图标
//    private String phone; //手机号，联系方式
    private String token;


    public HotelSearchReqDTO(Long hotelUserId){
        this.hotelUserId=hotelUserId;
    }
    public HotelSearchReqDTO(String token){
        this.token=token;
    }


}
