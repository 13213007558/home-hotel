package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.RoomReqDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.dto.response.RespRoomDTO;
import com.qiao.exception.BizException;
import com.qiao.model.Hotel;
import com.qiao.model.Room;
import com.qiao.repository.RoomRepository;
import com.qiao.util.Constant;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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
    @Autowired
    HotelService hotelService;


    /**
     * 获取宾馆的房间
     * @param hotelId
     * @return
     */
    @Cacheable(value = Constant.HOTEL_ROOMS, key = "#hotelId")
    public List<RespRoomDTO> rooms(Long hotelId) {
      EntityWrapper<Room> wrapper = this.buildRoomWrapper(hotelId);
      List<Room> rooms = roomRepository.selectList(wrapper);
      return getRespRoomDTOList(rooms);

    }
    public List<RespRoomDTO> rooms(List<Long> hotelIds) {
      EntityWrapper<Room> wrapper = this.buildRoomWrapper(hotelIds);
      List<Room> rooms = roomRepository.selectList(wrapper);
      return getRespRoomDTOList(rooms);
    }

    private List<RespRoomDTO> getRespRoomDTOList(List<Room> rooms){
      if(Objects.isNull(rooms)){
        return new ArrayList<>();
      }
      return rooms.stream().map(key->{
        RespRoomDTO dto=new RespRoomDTO();
        Hotel hotel = hotelService.selectById(key.getHotelId());
        BeanUtils.copyProperties(hotel,dto);
        BeanUtils.copyProperties(key,dto);
        return dto;
      }).collect(Collectors.toList());
    }
    /**
     * 添加房间
     * @return
     */
    @CacheEvict(value = Constant.HOTEL_ROOMS, key = "#dto.hotelId")
    public void insert(RoomReqDTO dto) {


      EntityWrapper<Room> wrapper = this.buildRoomWrapper(dto.getHotelId(),dto.getRoomNum());
      Integer count = roomRepository.selectCount(wrapper);
      if(count>0){
        throw new BizException(ResultMsg.ERROR_Room_Num_EXIST);
      }

      Room room=new Room();
      room.add(room);
      dto.setRoomId(null);
      BeanUtils.copyProperties(dto,room);

      roomRepository.insert(room);

    }

    /**
     * 修改房间
     * @return
     */
    @CacheEvict(value = Constant.HOTEL_ROOMS, key = "#dto.hotelId")
    public void update(RoomReqDTO dto) {
      Room room = roomRepository.selectById(dto.getRoomId());
      if(Objects.isNull(room)||room.getIsDelete()){
        throw new BizException(ResultMsg.ERROR_Room_NO_EXIST);
      }
      if(!room.getRoomNum().equals(dto.getRoomNum())){
        EntityWrapper<Room> wrapper = this.buildRoomWrapper(dto.getHotelId(),dto.getRoomNum());
        Integer count = roomRepository.selectCount(wrapper);
        if(count>0){
          throw new BizException(ResultMsg.ERROR_Room_Num_EXIST);
        }
      }
      room.update(room);
      BeanUtils.copyProperties(dto,room);

      roomRepository.updateById(room);

    }




}
