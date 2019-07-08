package com.qiao.controller.backEnd;

import com.qiao.dto.ResultData;
import com.qiao.dto.request.HotelUserReqDto;
import com.qiao.dto.request.ReqChangePasswordDto;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespLoginDto;
import com.qiao.model.HotelUser;
import com.qiao.service.LoginService;
import com.qiao.util.Constant;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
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
    @Value("${qiniu.url}")
    private String qiniuUrl;

    /**
     * 用户 账户密码登陆 密码需要在前端md5
     * @param msg
     * @return
     */
    @RequestMapping(value = "/login",method = RequestMethod.POST)
    public ResultData login(@RequestBody ReqLoginDTO msg) {
        String login = loginService.login(msg);
        return ResultData.ok(login);
    }

    /**
     * 修改密码
     * @param msg
     * @return
     */
    @RequestMapping(value = "/changePassword" ,method = RequestMethod.POST)
    public ResultData changePassword(@RequestBody ReqChangePasswordDto msg, HttpServletRequest request) {
        HotelUser user =(HotelUser) request.getAttribute(Constant.USER);
        loginService.changePassword(msg,user);
        return ResultData.OK;
    }
    /**
     * 获取用户信息
     * @return
     */
    @RequestMapping(value = "/msg" ,method = RequestMethod.POST)
    public ResultData<RespLoginDto> msg(HttpServletRequest request) {
        HotelUser user =(HotelUser) request.getAttribute(Constant.USER);
        RespLoginDto resp=new RespLoginDto();
        BeanUtils.copyProperties(user,resp);
        return ResultData.ok(resp);
    }
    /**
     * 修改用户信息
     * @return
     */
    @RequestMapping(value = "/update" ,method = RequestMethod.POST)
    public ResultData update(@Validated @RequestBody HotelUserReqDto msg, HttpServletRequest request) {
        HotelUser user =(HotelUser) request.getAttribute(Constant.USER);
        BeanUtils.copyProperties(msg,user);
        user.updateById();
        return ResultData.OK;
    }

   /**
     * 修改用户照片
     * @return
     */
    @RequestMapping(value = "/changeImg" ,method = RequestMethod.POST)
    public ResultData changeImg(String imgUrl, HttpServletRequest request) {
        HotelUser user =(HotelUser) request.getAttribute(Constant.USER);
        user.setIcon(qiniuUrl+imgUrl);
        user.updateById();
        return ResultData.ok(user.getIcon());
    }

}
