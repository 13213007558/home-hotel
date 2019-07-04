package com.qiao.model;


import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import com.qiao.dto.request.HotelReqDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

@TableName("hotel")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Hotel  extends BaseEntity implements Serializable{
  @TableId(type = IdType.AUTO)
  private Long hotelId;//宾馆id 自增id
  private String hotelName; //宾馆名称
  private Long hotelUserId; //宾馆管理员id
  private String address;  //宾馆地址
  private String icon;  //宾馆图标
  private String phone; //手机号，联系方式
  private Boolean sendMsg=false; //是否发送短信
  private String msgModel;//短信模版
  private String token;
  private Boolean status;  //状态
  private Boolean isDelete;  //是否删除


  @Override
  protected Serializable pkVal() {
    return this.hotelId;
  }




}
