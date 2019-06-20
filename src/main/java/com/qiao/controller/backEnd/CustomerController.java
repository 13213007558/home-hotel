package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespHotelDTO;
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
public class CustomerController {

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
  @RequestMapping(value = "/customer/customers", method = RequestMethod.POST)
  public ResultData<List<RespCustomDTO>> customers(Long hotelId, String orderDate, HttpServletRequest request) {

//    if (StringUtils.isEmpty(orderDate)) {
//      orderDate = DateUtil.formatDate(new Date(), "yyyyMMdd");
//    }
    List<RespCustomDTO> customDTOS = null;


    if (Objects.isNull(hotelId)) {

      HotelUser hotelUser = hotelService.getHotelUserByToken(request);

      List<Long> hotels = hotelService.getHotelIds(hotelUser.getHotelUserId());
      customDTOS = customerService.customers(hotels, orderDate);

    } else {
      customDTOS = customerService.customers(hotelId, orderDate);

    }
    return ResultData.ok(customDTOS);
  }



  /**
   * 商家添加用户信息
   *
   * @param customerRoom
   * @return
   */
  @RequestMapping(value = "/customer/add", method = RequestMethod.POST)
  public ResultData insert(@RequestBody CustomerRoomReqDTO customerRoom) {
    customerService.insert(customerRoom);
    return ResultData.OK;
  }

  /**
   * 删除用户信息
   *
   * @param id
   * @return
   */
  @RequestMapping(value = "/customer/removeCustomer", method = RequestMethod.POST)
  public ResultData removeCustomer(Long id) {
    customerService.removeCustomer(id);
    return ResultData.OK;
  }

  /**
   * 商家添加用户信息
   *
   * @param customerRoom
   * @return
   */
  @RequestMapping(value = "/customer/update", method = RequestMethod.POST)
  public ResultData update(@RequestBody CustomerRoomReqDTO customerRoom) {
    customerService.update(customerRoom);
    return ResultData.OK;
  }
  /**
   * 商家获取用户上传的照片
   *
   * @param customId
   * @return
   */
  @RequestMapping(value = "/customer/customerImgs", method = RequestMethod.POST)
  public ResultData<List<CustomImg>> customerImgs(Long customId) {
    if(Objects.isNull(customId)){
      return new ResultData<>(ResultMsg.ERROR_REQUEST_INFO);
    }
    List<CustomImg> imgs = customerService.getImgs(customId);
    return ResultData.ok(imgs);
  }


}
