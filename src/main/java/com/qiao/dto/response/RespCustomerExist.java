package com.qiao.dto.response;


import lombok.Data;

import java.util.Date;

@Data
public class RespCustomerExist {
  private Long customId;  //自增id
  private String customerName;  //客户姓名
  private String customerPhone; //客户手机号
  private Long roomId;  //房间id
  private String roomNum; //房间号（门上的号码）
  private String roomName;  //房间名称


}
