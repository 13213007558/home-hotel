package com.qiao.controller;

import com.qiao.dto.ResultData;
import com.qiao.dto.request.CustomerIndentityDTO;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.request.ReqCustomerImgDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Created by qiao
 */
@RestController
public class HotelController {

    @Autowired
    HotelService hotelService;
    /**
     * 商家添加用户信息
     * @param customerRoom
     * @return
     */
    @RequestMapping(value = "/hotel/add",method = RequestMethod.POST)
    public ResultData insert(@RequestBody CustomerRoomReqDTO customerRoom){
        hotelService.insert(customerRoom);
        return ResultData.OK;
    }

   /**
     * 商家添加用户信息
     * @param customerRoom
     * @return
     */
    @RequestMapping(value = "/hotel/update",method = RequestMethod.POST)
    public ResultData update(@RequestBody CustomerRoomReqDTO customerRoom){
        hotelService.update(customerRoom);
        return ResultData.OK;
    }

    /**
     * 获取商铺信息
     * @return
     */
    @RequestMapping(value = "/hotel/hotels",method = RequestMethod.POST)
    public ResultData hotels(HttpServletRequest request){
        List<RespHotelDTO> hotels = hotelService.getHotels(hotelService.getHotelUserByToken(request).getHotelUserId());
        return ResultData.ok(hotels);
    }
    /**
     * 商家获取用户信息
     * @param hotelId
     * @return
     */
    @RequestMapping(value = "/hotel/customers",method = RequestMethod.POST)
    public ResultData<List<RespCustomDTO>> customers(Long hotelId,String orderDate){
        List<RespCustomDTO> customDTOS = hotelService.customers(hotelId, orderDate);
        return ResultData.ok(customDTOS);
    }

}
