package com.qiao.model;


import com.baomidou.mybatisplus.activerecord.Model;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;
@TableName("custom")
@Data
@ToString
public class Custom  extends Model<Custom> {
  @TableId(type = IdType.AUTO)
  private Long customId;  //自增id
  private Long roomId;  //房间id
  private String roomNum; //房间号（门上的号码）
  private String roomName;  //房间名称
  private Long hotelId; //宾馆id
  private String roomPassword;  //房间密码
  private String customerName;  //客户姓名
  private String customerPhone; //客户手机号
  private Boolean isIn=false;    //是否入住（是否上传身份证照片），0:未上传，1:上传
  private String orderDate;//订单日期，yyyyMMdd
  private Date inTime;  //上传照片时间
  private Boolean isSendMsg=false;//是否发送短信，0:未发送，1:已发送
  private String msgDetail;//短信内容
  private Boolean isDelete=false;//是否删除
  private Date modifiedOn;  //修改时间
  private Date createdOn;   //创建时间

  public Custom(Room room ){
    this.roomId=room.getRoomId();
    this.roomNum=room.getRoomNum();
    this.roomName=room.getRoomName();
    this.hotelId=room.getHotelId();

  }

  public void setRoom(Room room ){
    this.roomId=room.getRoomId();
    this.roomNum=room.getRoomNum();
    this.roomName=room.getRoomName();
    this.hotelId=room.getHotelId();
  }


  @Override
  protected Serializable pkVal() {
    return this.customId;
  }
}
