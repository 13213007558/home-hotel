package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.request.RoomReqDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.dto.response.RespRoomDTO;
import com.qiao.model.CustomImg;
import com.qiao.model.HotelUser;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import com.qiao.service.RoomService;
import com.qiao.util.Constant;
import com.qiao.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Created by qiao
 */
@RestController
public class RoomController {

  @Autowired
  HotelService hotelService;
  @Autowired
  RoomService roomService;
  @Autowired
  CustomerService customerService;



  /**
   * 获取商铺房间
   *
   * @return
   */
  @RequestMapping(value = "/room/rooms", method = RequestMethod.POST)
  public ResultData<List<RespRoomDTO>> rooms(Long hotelId,HttpServletRequest request) {
    List<RespRoomDTO> rooms= null;
    if(Objects.isNull(hotelId)||0==hotelId){
      List<Long> hotelIds = hotelService.getHotelIds(((HotelUser) request.getAttribute(Constant.USER)).getHotelUserId());
      rooms=roomService.rooms(hotelIds);
    }else{

      rooms = roomService.rooms(hotelId);
    }
    return ResultData.ok(rooms);
  }
  /**
   * 添加房间
   *
   * @return
   */
  @RequestMapping(value = "/room/add", method = RequestMethod.POST)
  public ResultData insert(@RequestBody RoomReqDTO dto) {
    roomService.insert(dto);
    return ResultData.OK;
  }

  /**
   * 修改房间
   *
   * @return
   */
  @RequestMapping(value = "/room/update", method = RequestMethod.POST)
  public ResultData update(@RequestBody RoomReqDTO dto) {
    roomService.update(dto);
    return ResultData.OK;
  }


}
