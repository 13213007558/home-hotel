package com.qiao.controller;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.dto.response.RespRoomDTO;
import com.qiao.model.CustomImg;
import com.qiao.model.HotelUser;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import com.qiao.service.RoomService;
import com.qiao.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Created by qiao
 */
@RestController
public class HotelController {

  @Autowired
  HotelService hotelService;
  @Autowired
  RoomService roomService;
  @Autowired
  CustomerService customerService;

  /**
   * 商家获取用户信息
   *
   * @param hotelId
   * @return
   */
  @RequestMapping(value = "/hotel/customers", method = RequestMethod.POST)
  public ResultData<List<RespCustomDTO>> customers(Long hotelId, String orderDate, HttpServletRequest request) {

    if (StringUtils.isEmpty(orderDate)) {
      orderDate = DateUtil.formatDate(new Date(), "yyyyMMdd");
    }
    List<RespCustomDTO> customDTOS = null;


    if (Objects.isNull(hotelId)) {

      HotelUser hotelUser = hotelService.getHotelUserByToken(request);

      List<Long> hotels = hotelService.getHotelIds(hotelUser.getHotelUserId());
      customDTOS = hotelService.customers(hotels, orderDate);

    } else {
      customDTOS = hotelService.customers(hotelId, orderDate);

    }
    return ResultData.ok(customDTOS);
  }

  /**
   * 获取商铺信息
   *
   * @return
   */
  @RequestMapping(value = "/hotel/hotels", method = RequestMethod.POST)
  public ResultData<List<RespHotelDTO>> hotels(HttpServletRequest request) {
    List<RespHotelDTO> hotels = hotelService.getHotels(hotelService.getHotelUserByToken(request).getHotelUserId());
    return ResultData.ok(hotels);
  }
  /**
   * 获取商铺信息
   *
   * @return
   */
  @RequestMapping(value = "/hotel/rooms", method = RequestMethod.POST)
  public ResultData<List<RespRoomDTO>> rooms(Long hotelId) {
    if(Objects.isNull(hotelId)){
      return new ResultData<>(ResultMsg.ERROR_REQUEST_INFO);
    }
    List<RespRoomDTO> rooms = roomService.rooms(hotelId);
    return ResultData.ok(rooms);
  }

  /**
   * 商家添加用户信息
   *
   * @param customerRoom
   * @return
   */
  @RequestMapping(value = "/hotel/add", method = RequestMethod.POST)
  public ResultData insert(@RequestBody CustomerRoomReqDTO customerRoom) {
    hotelService.insert(customerRoom);
    return ResultData.OK;
  }

  /**
   * 删除用户信息
   *
   * @param id
   * @return
   */
  @RequestMapping(value = "/hotel/removeCustomer", method = RequestMethod.POST)
  public ResultData removeCustomer(Long id) {
    hotelService.removeCustomer(id);
    return ResultData.OK;
  }

  /**
   * 商家添加用户信息
   *
   * @param customerRoom
   * @return
   */
  @RequestMapping(value = "/hotel/update", method = RequestMethod.POST)
  public ResultData update(@RequestBody CustomerRoomReqDTO customerRoom) {
    hotelService.update(customerRoom);
    return ResultData.OK;
  }
  /**
   * 商家获取用户上传的照片
   *
   * @param customId
   * @return
   */
  @RequestMapping(value = "/hotel/customerImgs", method = RequestMethod.POST)
  public ResultData<List<CustomImg>> customerImgs(Long customId) {
    if(Objects.isNull(customId)){
      return new ResultData<>(ResultMsg.ERROR_REQUEST_INFO);
    }
    List<CustomImg> imgs = customerService.getImgs(customId);
    return ResultData.ok(imgs);
  }


}
