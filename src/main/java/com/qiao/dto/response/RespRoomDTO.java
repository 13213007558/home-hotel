package com.qiao.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RespRoomDTO implements Serializable {
  private Long roomId;//房间id
  private String roomNum;//房间号
  private String roomName;//房间名称
  private Long hotelId;//宾馆id


  private String roomPassword;//房间密码

  private String hotelName; //宾馆名称
  private String address;  //宾馆地址
}
