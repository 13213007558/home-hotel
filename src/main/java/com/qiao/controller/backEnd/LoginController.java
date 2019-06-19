package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.ReqChangePasswordDto;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.dto.response.RespLoginDto;
import com.qiao.model.HotelUser;
import com.qiao.service.LoginService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * Created by qiao
 */
@RestController
public class LoginController {
    @Autowired
    private LoginService loginService;

    /**
     * 用户 账户密码登陆 密码需要在前端md5
     * @param msg
     * @return
     */
    @RequestMapping(value = "/hotel/login",method = RequestMethod.POST)
    public ResultData<RespLoginDto> login(@RequestBody ReqLoginDTO msg) {
        RespLoginDto login = loginService.login(msg);
        return ResultData.ok(login);
    }

    /**
     * 修改密码
     * @param msg
     * @return
     */
    @RequestMapping(value = "/changePassword" ,method = RequestMethod.POST)
    public ResultData changePassword(@RequestBody ReqChangePasswordDto msg, HttpServletRequest request) {
        HotelUser user = loginService.getHotelUserByToken(request);
        loginService.changePassword(msg,user);
        return ResultData.OK;
    }

}
