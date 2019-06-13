package com.qiao.dto.request;


import lombok.Data;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@Data
@ToString
public class ReqCustomerImgDTO {
  private Long customId;  //自增id

  private List<String> imgs;//图片路径

}
