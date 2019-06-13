package com.qiao.dto.request;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class HotelUserSearchReqDTO{
  private String username;  //登录号

  private String cnName;
  private String phone; //手机号
  private Boolean statusCode;  //状态码：1=正常，0=禁止登录

  public HotelUserSearchReqDTO(String username){
      this.username=username;
  }


}
