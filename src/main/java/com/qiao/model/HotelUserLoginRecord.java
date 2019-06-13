package com.qiao.model;


import com.baomidou.mybatisplus.activerecord.Model;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

@TableName("hotel_user_login_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class HotelUserLoginRecord  extends Model<HotelUserLoginRecord> {
  @TableId(type = IdType.AUTO)
  private long loginRecordId;//自增id
  private long hotelUserId;//宾馆管理人id
  private Date loginTime;//登录时间
  private String loginIp; //登录ip
  private long loginTimes;  //登录次数

  @Override
  protected Serializable pkVal() {
    return this.loginRecordId;
  }
}
