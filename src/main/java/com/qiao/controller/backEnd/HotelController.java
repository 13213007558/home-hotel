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
import com.qiao.model.Hotel;
import com.qiao.model.HotelUser;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import com.qiao.service.RoomService;
import com.qiao.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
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

  @Autowired
  private QrCodeConfig qrCodeConfig;



  /**
   * 获取商铺信息
   *
   * @return
   */
  @RequestMapping(value = "/hotel/hotels", method = RequestMethod.POST)
  public ResultData<List<RespHotelDTO>> hotels(HttpServletRequest request) {
    List<RespHotelDTO> hotels = hotelService.getHotels(((HotelUser) request.getAttribute(Constant.USER)).getHotelUserId());
    return ResultData.ok(hotels);
  }

  /**
   * 添加宾馆
   *
   * @return
   */
  @RequestMapping(value = "/hotel/add", method = RequestMethod.POST)
  public ResultData insert(@RequestBody HotelReqDTO dto,HttpServletRequest request) {
    dto.setHotelUserId(((HotelUser) request.getAttribute(Constant.USER)).getHotelUserId());
    hotelService.insert(dto);
    return ResultData.OK;
  }

  /**
   * 修改宾馆
   *
   * @return
   */
  @RequestMapping(value = "/hotel/update", method = RequestMethod.POST)
  public ResultData update(@RequestBody HotelReqDTO dto,HttpServletRequest request) {
    dto.setHotelUserId(((HotelUser) request.getAttribute(Constant.USER)).getHotelUserId());

    hotelService.update(dto);
    return ResultData.OK;
  }


  /**
   * 车贴生成
   *
   * @param id
   * @return
   */
  @GetMapping("/hotel/{id}/sticker")
  public ResultData<String> sticker(@PathVariable Long  id) throws IOException {

    Hotel hotel = hotelService.selectById(id);
    if(Objects.isNull(hotel)||hotel.getIsDelete()){
      return new ResultData<>(ResultMsg.ERROR_Hotel_NO_EXIST);
    }

    String token = hotel.getToken();
    if(StringUtils.isEmpty(token)){
      token = MD5Util.createHotelToken(hotel.getHotelId());
      hotel.setToken(token);
      hotel.updateById();
    }
     String hotelTokenOne = MD5Util.getHotelTokenOne(token);
     String hotelTokenTwo = MD5Util.getHotelTokenTwo(token);

    BufferedImage qrcode = new QrCodeGenerator(qrCodeConfig)
        .setContent(QrConfig.QR_CONTENT.replace("{id1}", hotelTokenOne).replace("{id2}", hotelTokenTwo))
        .setLabel( hotel.getHotelName())
        .build();
    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      ImageIO.write(qrcode, "jpg", out);
      String base64String = Base64.getEncoder().encodeToString(out.toByteArray());
      return new ResultData<>(ResultData.OK_CODE, "success", "data:img/jpg;base64," + base64String);
    }
  }

}
