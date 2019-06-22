package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.*;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.exception.BizException;
import com.qiao.model.*;
import com.qiao.repository.CustomerImgRepository;
import com.qiao.repository.CustomerRepository;
import com.qiao.repository.HotelRepository;
import com.qiao.repository.HotelUserRepository;
import com.qiao.util.Constant;
import com.qiao.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Created by qiao
 */
@Service
public class BaseService {

    @Autowired
    public JwtUtil jwtUtil;


    public EntityWrapper<Hotel> buildWrapper(HotelSearchReqDTO searchReqDTO) {
        EntityWrapper<Hotel> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .eq(searchReqDTO.getHotelUserId() != null, "hotel_user_id", searchReqDTO.getHotelUserId())
                .eq(searchReqDTO.getHotelId() != null, "hotel_id", searchReqDTO.getHotelId())
                .eq(searchReqDTO.getToken() != null, "token", searchReqDTO.getToken())
               ;
        return wrapper;
    }
    public EntityWrapper<Custom> buildWrapper(CustomerSearchReqDTO searchReqDTO) {
        EntityWrapper<Custom> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", ((byte)0))
                .eq(!StringUtils.isEmpty(searchReqDTO.getCustomerPhone()), "customer_phone", searchReqDTO.getCustomerPhone())
                .eq(searchReqDTO.getHotelId() != null, "hotel_id", searchReqDTO.getHotelId())
                .eq(searchReqDTO.getRoomId() != null, "room_id", searchReqDTO.getRoomId())
                .eq(!StringUtils.isEmpty(searchReqDTO.getOrderDate() ), "order_date", searchReqDTO.getOrderDate())
               ;
        return wrapper;
    }
    public EntityWrapper<HotelUser> buildWrapper(HotelUserSearchReqDTO searchReqDTO) {
        EntityWrapper<HotelUser> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .eq(searchReqDTO.getPhone() != null, "phone", searchReqDTO.getPhone())
                .like(searchReqDTO.getCnName() != null, "cn_name", searchReqDTO.getCnName())
                .eq(searchReqDTO.getStatusCode() != null, "status_code", searchReqDTO.getStatusCode())
                .eq(searchReqDTO.getUsername() != null, "username", searchReqDTO.getUsername())
               ;
        return wrapper;
    }

    public EntityWrapper<CustomImg> buildWrapper(Long customId) {
        EntityWrapper<CustomImg> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .eq(!Objects.isNull(customId ), "custom_id", customId);
        return wrapper;
    }

    public EntityWrapper<Room> buildRoomWrapper(Long hotelId) {
        EntityWrapper<Room> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .eq(!Objects.isNull(hotelId ), "hotel_id", hotelId);
        return wrapper;
    }
    public EntityWrapper<Room> buildRoomWrapper(List<Long> hotelIds) {
        EntityWrapper<Room> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .in(!Objects.isNull(hotelIds ), "hotel_id", hotelIds);
        return wrapper;
    }
    public EntityWrapper<Room> buildRoomWrapper(Long hotelId,String roomNum) {
        EntityWrapper<Room> wrapper = new EntityWrapper();
        //组装查询条件
        wrapper.eq( "is_delete", 0)
                .eq(!Objects.isNull(hotelId ), "hotel_id", hotelId)
                .eq(!Objects.isNull(roomNum ), "room_num", roomNum);
        return wrapper;
    }




    /**
     * 根据token获取用户信息
     * @return
     */
    public HotelUser getHotelUserByToken(HttpServletRequest request) {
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
