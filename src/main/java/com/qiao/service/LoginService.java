package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.HotelUserSearchReqDTO;
import com.qiao.dto.request.ReqChangePasswordDto;
import com.qiao.dto.request.ReqLoginDTO;
import com.qiao.dto.response.RespLoginDto;
import com.qiao.exception.BizException;
import com.qiao.model.Hotel;
import com.qiao.model.HotelUser;
import com.qiao.repository.HotelRepository;
import com.qiao.repository.HotelUserRepository;
import com.qiao.util.Constant;
import com.qiao.util.JwtUtil;
import com.qiao.util.MD5Util;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * Created by qiao
 */
@Service
@Transactional
public class LoginService extends BaseService{

    @Autowired
    private HotelUserRepository hotelUserRepository;



    /**
     * 登陆 验证 获取token
     * @param msg
     * @return
     */
    public RespLoginDto login(ReqLoginDTO msg) {
        //用户是否存在
        EntityWrapper<HotelUser> wrapper = buildWrapper(new HotelUserSearchReqDTO(msg.getUsername()));
        List<HotelUser> users = hotelUserRepository.selectList(wrapper);
        if (CollectionUtils.isEmpty(users)) {
            throw new BizException(ResultMsg.ERROR_USER_NOT_EXIST);
        }
        HotelUser user = users.get(0);

        //密码是否正确
        if (!user.checkPasswordRight(msg.getPassword())) {
            throw new BizException(ResultMsg.ERROR_USER_PASSWORD_ERROR);
        }

        if (!user.getStatusCode()) {
            throw new BizException(ResultMsg.ERROR_USER_INVALID);
        }

        //获取token
        String token = getTheJJWTToken(user);
        RespLoginDto respLoginDto = new RespLoginDto();
        BeanUtils.copyProperties(user,respLoginDto);
        respLoginDto.setAccessToken(token);

        return respLoginDto;
    }

    private String getTheJJWTToken(HotelUser user) {
        String token = jwtUtil.createToken(String.valueOf(user.getHotelUserId()), user.getUsername(), Constant.TOKEN_TTL);
        return token;
    }


    public void changePassword(ReqChangePasswordDto msg, HotelUser user) {
        Boolean right = user.checkPasswordRight(msg.getOldPassword());
        if (right) {
            user.changePassword(msg.getNewPassword());
            hotelUserRepository.updateById(user);
        }else {
            throw new BizException(ResultMsg.ERROR_USER_PASSWORD_ERROR);
        }
    }


}
