package com.qiao.dto.request;


import lombok.Data;

import java.util.Date;

@Data
public class HotelReqDTO {
  private Long hotelId;//宾馆id 自增id
  private String hotelName; //宾馆名称
  private Long hotelUserId; //宾馆管理员id
  private String address;  //宾馆地址
  private String icon;  //宾馆图标
  private String phone; //手机号，联系方式
  private Boolean sendMsg=false; //是否发送短信
  private String msgModel;//短信模版
  private Boolean status;  //状态


}
