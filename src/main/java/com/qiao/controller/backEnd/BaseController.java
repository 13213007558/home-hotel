package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.RoomReqDTO;
import com.qiao.dto.response.RespRoomDTO;
import com.qiao.exception.BizException;
import com.qiao.model.BaseEntity;
import com.qiao.model.HotelUser;
import com.qiao.service.CustomerService;
import com.qiao.service.HotelService;
import com.qiao.service.RoomService;
import com.qiao.util.Constant;
import com.qiao.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * Created by qiao
 */
@RestController
public class BaseController {

  @Autowired
  public JwtUtil jwtUtil;
  @Autowired
  private RedisTemplate<Object,Object> redisTemplate;
  /**
   * 根据token获取用户信息
   * @return
   */
  public HotelUser token(HttpServletRequest request) {
    String accessToken = request.getHeader("accessToken");
    if(StringUtils.isBlank(accessToken)){
      throw new BizException(ResultMsg.ERROR_Login);
    }

    Claims claims = jwtUtil.parseToken(accessToken);
    BaseEntity baseEntity = new HotelUser().selectById(Long.valueOf(claims.getId()));
    if(!Objects.isNull(baseEntity)){
      return (HotelUser)baseEntity;
    }
    throw new BizException(ResultMsg.ERROR_Login);

  }





}
