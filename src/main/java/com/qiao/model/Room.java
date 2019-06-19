package com.qiao.model;


import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

@TableName("room")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Room  extends BaseEntity{
  @TableId(type = IdType.AUTO,value="room_id")
  private Long roomId;//房间id
  private String roomNum;//房间号
  private String roomName;//房间名称
  private Long hotelId;//宾馆id
  private String roomPassword;//房间密码
  private Boolean isDelete=false;//是否删除


  @Override
  protected Serializable pkVal() {
    return this.roomId;
  }
}
