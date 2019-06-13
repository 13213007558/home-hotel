package com.qiao.dto.response;


import lombok.Data;

import java.util.Date;

@Data
public class RespHotelDTO {
  private Long hotelId;//宾馆id 自增id
  private String hotelName; //宾馆名称
  private Long hotelUserId; //宾馆管理员id
  private String address;  //宾馆地址
  private String icon;  //宾馆图标
  private String phone; //手机号，联系方式
  private Boolean sendMsg=false; //是否发送短信
  private String msgModel;//短信模版
  private Boolean isDelete;  //是否删除
  private Date modifiedOn;  //修改时间
  private Date createdOn;   //创建时间
  private String createdBy="qiao";   //创建人
  private String modifiedBy="qiao";    //修改人



}
