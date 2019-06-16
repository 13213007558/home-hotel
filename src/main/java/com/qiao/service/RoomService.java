package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.request.CustomerSearchReqDTO;
import com.qiao.dto.request.HotelSearchReqDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.dto.response.RespRoomDTO;
import com.qiao.exception.BizException;
import com.qiao.model.Custom;
import com.qiao.model.Hotel;
import com.qiao.model.Room;
import com.qiao.repository.CustomerRepository;
import com.qiao.repository.HotelRepository;
import com.qiao.repository.RoomRepository;
import com.qiao.util.Constant;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Created by qiao
 */
@Service
@Transactional
public class RoomService extends BaseService{

    @Autowired
    private RoomRepository roomRepository;



    /**
     * 获取宾馆的房间
     * @param hotelId
     * @return
     */
    @Cacheable(value = Constant.HOTEL_ROOMS, key = "#hotelId")
    public List<RespRoomDTO> rooms(Long hotelId) {
      EntityWrapper<Room> wrapper = this.buildRoomWrapper(hotelId);
      List<Room> rooms = roomRepository.selectList(wrapper);
      if(Objects.isNull(rooms)){
        return new ArrayList<>();
      }
      return rooms.stream().map(key->{
        RespRoomDTO dto=new RespRoomDTO();
        BeanUtils.copyProperties(key,dto);
        return dto;
      }).collect(Collectors.toList());
    }




}
