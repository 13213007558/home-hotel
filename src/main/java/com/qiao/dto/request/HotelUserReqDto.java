package com.qiao.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.NotEmpty;

import java.io.Serializable;

/**
 * qiao
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelUserReqDto implements Serializable {
    @Length(min = 1,max=8,message = "名称不能为空，且不能超过40个字")
    private String cnName;
    @NotEmpty(message = "联系电话不能为空")
    private String phone; //手机号
    private String email;



}
