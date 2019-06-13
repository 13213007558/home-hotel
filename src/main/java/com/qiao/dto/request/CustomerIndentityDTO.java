package com.qiao.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Created by qiao
 */
@Data
@AllArgsConstructor
public class CustomerIndentityDTO {
    private String phone;//手机号
    private Long hotelId;//宾馆id
    private List<String> imgs;//图片

    public CustomerIndentityDTO(String phone,Long hotelId){
        this.phone=phone;
        this.hotelId=hotelId;
    }
}
