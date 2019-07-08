package com.qiao.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * Created by qiao
 */
@Data
@AllArgsConstructor
public class CustomerIndentityDTO {
    @NotEmpty(message = "联系电话不能为空")
    private String phone;//手机号
    @NotNull(message = "宾馆不能为空")
    private Long hotelId;//宾馆id
    private List<String> imgs;//图片

    public CustomerIndentityDTO(String phone,Long hotelId){
        this.phone=phone;
        this.hotelId=hotelId;
    }
}
