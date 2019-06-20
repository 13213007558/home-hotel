package com.qiao.controller.frontEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.request.CustomerIndentityDTO;
import com.qiao.dto.request.ReqCustomerImgDTO;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created by qiao
 */
@RestController("frontCustomerController")
@RequestMapping("/front")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    /**
     * 根据手机号获取用户信息,是否有入住信息
     * @param phone
     * @return
     */
    @RequestMapping(value = "/customer/exist",method = RequestMethod.POST)
    public ResultData<List<RespCustomerExist>> msg(String phone,Long hotelId) {
        List<RespCustomerExist> msg = customerService.msg(new CustomerIndentityDTO(phone, hotelId));
        return ResultData.ok(msg);
    }
    /**
     * 根据customerId获取信息
     * @param customId
     * @return
     */
    @RequestMapping(value = "/customer/msg",method = RequestMethod.POST)
    public ResultData<RespCustomDTO> msg(Long customId) {
        RespCustomDTO detail = customerService.detail(customId);
        return ResultData.ok(detail);
    }




    /**
     * 用户上传身份证照片，获取房间号和密码
     * @param customerImgs
     * @return
     */
    @RequestMapping(value = "/customer/uploadImg",method = RequestMethod.POST)
    public ResultData<RespCustomDTO> uploadImg(@RequestBody ReqCustomerImgDTO customerImgs) {
        RespCustomDTO respCustomDTO = customerService.uploadImg(customerImgs);
        return ResultData.ok(respCustomDTO);
    }
}
