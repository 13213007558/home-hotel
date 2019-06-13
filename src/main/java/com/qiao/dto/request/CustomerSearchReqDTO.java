package com.qiao.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;


@Data
public class CustomerSearchReqDTO implements Serializable {
    private Long customId;  //自增id
    private Long roomId;  //房间id
    private String roomNum; //房间号（门上的号码）
    private String roomName;  //房间名称
    private Long hotelId; //宾馆id
    private String customerName;  //客户姓名
    private String customerPhone; //客户手机号
    private Boolean isIn;    //是否入住（是否上传身份证照片），0:未上传，1:上传
    private String orderDate;//订单日期，yyyyMMdd
    private Date inTime;  //上传照片时间
    private Boolean isSendMsg;//是否发送短信，0:未发送，1:已发送

    public CustomerSearchReqDTO(Long hotelId,String customerPhone,String orderDate){
        this.hotelId=hotelId;
        this.customerPhone=customerPhone;
        this.orderDate=orderDate;
    }

    public CustomerSearchReqDTO(Long hotelId,String orderDate){
        this.hotelId=hotelId;
        this.orderDate=orderDate;
    }
}
