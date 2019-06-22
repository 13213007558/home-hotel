package com.qiao.controller.frontEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerIndentityDTO;
import com.qiao.dto.request.ReqCustomerImgDTO;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.exception.BizException;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.swing.plaf.basic.BasicIconFactory;
import java.util.List;
import java.util.Objects;

/**
 * Created by qiao
 */
@RestController("frontCustomerController")
@RequestMapping("/front")
public class CustomerController {

    @Autowired
    CustomerService customerService;
    @Autowired
    HotelService hotelService;

    /**
     * 根据手机号获取用户信息,是否有入住信息
     * @param phone
     * @return
     */
    @RequestMapping(value = "/customer/exist",method = RequestMethod.POST)
    public ResultData<List<RespCustomerExist>> msg(String phone,HttpServletRequest request) {
        String token = getToken(request);
        RespHotelDTO respHotelDTO = hotelService.selectByToken(token);
        List<RespCustomerExist> msg = customerService.msg(new CustomerIndentityDTO(phone, respHotelDTO.getHotelId()));
        return ResultData.ok(msg);
    }
    /**
     * 根据token信息获取宾馆信息
     * @return
     */
    @RequestMapping(value = "/customer/token",method = RequestMethod.POST)
    public ResultData<RespHotelDTO> msg(HttpServletRequest request) {
        String token = getToken(request);
        RespHotelDTO respHotelDTO = hotelService.selectByToken(token);
        return ResultData.ok(respHotelDTO);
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

    private String getToken(HttpServletRequest request){
        String token = request.getHeader("token");
        if(StringUtils.isEmpty(token)){
            throw new BizException( ResultMsg.ERROR_REQUEST_INFO);
        }
        return token;

    }



}
