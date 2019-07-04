package com.qiao.filter;

import com.qiao.dto.ResultMsg;
import com.qiao.exception.BizException;
import com.qiao.model.BaseEntity;
import com.qiao.model.HotelUser;
import com.qiao.util.Constant;
import com.qiao.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Objects;

@Component
public class LoginInterceptor implements HandlerInterceptor {
  @Autowired
  public JwtUtil jwtUtil;
  //这个方法是在访问接口之前执行的，我们只需要在这里写验证登陆状态的业务逻辑，就可以在用户调用指定接口之前验证登陆状态了
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
    String accessToken = request.getHeader("accessToken");
    if(StringUtils.isBlank(accessToken)){
      throw new BizException(ResultMsg.ERROR_Login);
    }

    Claims claims = jwtUtil.parseToken(accessToken);
    BaseEntity baseEntity = new HotelUser().selectById(Long.valueOf(claims.getId()));
    if(!Objects.isNull(baseEntity)){
      request.setAttribute(Constant.USER,baseEntity);
      return true;
    }
    throw new BizException(ResultMsg.ERROR_Login);

  }

  public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
  }

  public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
  }
}

