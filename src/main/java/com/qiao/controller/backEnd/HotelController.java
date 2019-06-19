package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.request.HotelReqDTO;
import com.qiao.dto.request.RoomReqDTO;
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
   * 添加房间
   *
   * @return
   */
  @RequestMapping(value = "/hotel/add", method = RequestMethod.POST)
  public ResultData insert(@RequestBody HotelReqDTO dto,HttpServletRequest request) {
    dto.setHotelUserId(hotelService.getHotelUserByToken(request).getHotelUserId());
    hotelService.insert(dto);
    return ResultData.OK;
  }

  /**
   * 修改房间
   *
   * @return
   */
  @RequestMapping(value = "/hotel/update", method = RequestMethod.POST)
  public ResultData update(@RequestBody HotelReqDTO dto,HttpServletRequest request) {
    dto.setHotelUserId(hotelService.getHotelUserByToken(request).getHotelUserId());

    hotelService.update(dto);
    return ResultData.OK;
  }

}
