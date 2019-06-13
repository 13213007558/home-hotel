package com.qiao.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomerRoomReqDTO {

  private Long customerId;
  private Long roomId;  //房间id
  private String roomPassword;  //房间密码
  private String customerName;  //客户姓名
  private String customerPhone; //客户手机号
  private String orderDate;//订单日期，yyyyMMdd



}
