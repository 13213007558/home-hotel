package com.qiao.model;


import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import com.qiao.util.MD5Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.util.UUID;

@TableName("hotel_user")
@Data
@ToString
public class HotelUser  extends BaseEntity implements Serializable{
  @TableId(type = IdType.AUTO)
  private Long hotelUserId;//宾馆管理员id
  private String username;  //登录号
  private String password;  //密码
  private String salt;//

  private String cnName;
  private String phone; //手机号
  private String email;
  private String icon;
  private Boolean statusCode;  //状态码：1=正常，0=禁止登录
  private Boolean isDelete;//是否删除

  public HotelUser(){}

  public HotelUser(String username, String password, String cnName, String email,String phone,String icon) {
    this.username = username;
    this.salt = UUID.randomUUID().toString();
    this.password = encryptPassword(password);
    this.cnName = cnName;
    this.email = email;
    this.phone = phone;

    this.add(this) ;
    this.icon = icon;

  }
  //前端传进来的密码也应该是MD5摘要过的password
  private String encryptPassword(String password) {
    return MD5Util.encryptMD5(salt+ password);
  }

  //更新entity信息
  public void updateInfo(String cnName, String email, String phone) {
    if (!StringUtils.isEmpty(cnName)) {
      this.cnName = cnName;
    }
    if (!StringUtils.isEmpty(email)) {
      this.email = email;
    }
    if (!StringUtils.isEmpty(phone)) {
      this.phone = phone;
    }
    this.update(this) ;

  }

  //验证密码
  public Boolean checkPasswordRight(String incomePassword) {
    return this.password.equals(encryptPassword(incomePassword));
  }

  //修改密码
  public void changePassword(String newPassword) {
    this.salt = UUID.randomUUID().toString();
    this.password = encryptPassword(newPassword);
  }


  @Override
  protected Serializable pkVal() {
    return this.hotelUserId;
  }
}
