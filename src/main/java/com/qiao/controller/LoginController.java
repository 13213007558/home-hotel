package com.qiao.controller;

import com.qiao.dto.ResultData;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespLoginDto;
import com.qiao.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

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
}
