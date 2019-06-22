package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.request.HotelReqDTO;
import com.qiao.dto.request.HotelSearchReqDTO;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.exception.BizException;
import com.qiao.model.BaseEntity;
import com.qiao.model.Hotel;
import com.qiao.repository.HotelRepository;
import com.qiao.util.Constant;
import com.qiao.util.MD5Util;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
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
public class HotelService extends BaseService{

    @Autowired
    private HotelRepository hotelRepository;

  /**
     * 获取商铺信息
     * @param hotelUserId
     * @return
     */
    public List<RespHotelDTO> getHotels(Long hotelUserId) {
      List<Hotel> hotels = getHotelsByUserId(hotelUserId);
      if(CollectionUtils.isEmpty(hotels)){
             return new ArrayList<>();
         }
         return hotels.stream().map(key->{
             RespHotelDTO dto=new RespHotelDTO();
             BeanUtils.copyProperties(key,dto);
             return dto;
         }).collect(Collectors.toList());
    }

    @Cacheable(value = { Constant.HOTEL}, key = "#hotelId")
    public Hotel selectById(Long hotelId){
      return  hotelRepository.selectById(hotelId);
    }

    public RespHotelDTO selectByToken(String token){
      EntityWrapper<Hotel> wrapper = this.buildWrapper(new HotelSearchReqDTO(token));
      List<Hotel> hotels = hotelRepository.selectList(wrapper);
      if(CollectionUtils.isEmpty(hotels)){
        throw new BizException(ResultMsg.ERROR_Hotel_NO_EXIST);
      }
      RespHotelDTO dto=new RespHotelDTO();
      BeanUtils.copyProperties(hotels.get(0),dto);
      return dto;

    }


  /**
     * 获取商铺id
     *
     * @param hotelUserId
     * @return
     */
    public List<Long> getHotelIds(Long hotelUserId) {
        List<Hotel> hotels = getHotelsByUserId(hotelUserId);
         if(CollectionUtils.isEmpty(hotels)){
             return new ArrayList<>();
         }
         return hotels.stream().map(Hotel::getHotelId).collect(Collectors.toList());
    }



    @Cacheable(value = { Constant.HOTELS}, key = "#hotelUserId")
    public List<Hotel> getHotelsByUserId(Long hotelUserId){
        EntityWrapper<Hotel> wrapper = this.buildWrapper(new HotelSearchReqDTO(hotelUserId));
      List<Hotel> hotels = hotelRepository.selectList(wrapper);
      return hotels;
    }

    @CacheEvict(value = { Constant.HOTELS}, key = "#dto.hotelUserId")
    public void insert(HotelReqDTO dto){
      dto.setHotelId(null);
      Hotel hotel=new Hotel();
      BeanUtils.copyProperties(dto,hotel);
      hotel.setCreatedOn(new Date());
      hotelRepository.insert(hotel);
      String hotelToken = MD5Util.createHotelToken(hotel.getHotelId());
      hotel.setToken(hotelToken);
      hotel.updateById();

    }
  @Caching(evict = {
      @CacheEvict(value = { Constant.HOTELS}, key = "#dto.hotelUserId"),
      @CacheEvict(value = { Constant.HOTEL}, key = "#dto.hotelId")
  })
  public void update(HotelReqDTO dto){
      Hotel hotel = this.selectById(dto.getHotelId());
      if(Objects.isNull(hotel)||hotel.getIsDelete()){
        throw new BizException(ResultMsg.ERROR_Hotel_NO_EXIST);
      }
    if(!hotel.getHotelUserId().equals(dto.getHotelUserId())){
      throw new BizException(ResultMsg.ERROR_DELETE_ERROR);
    }
      BeanUtils.copyProperties(dto,hotel);
      hotel.setModifiedOn(new Date());

      hotelRepository.updateById(hotel);

    }
    @Caching(evict = {
        @CacheEvict(value = { Constant.HOTELS}, key = "#dto.hotelUserId"),
        @CacheEvict(value = { Constant.HOTEL}, key = "#dto.hotelId")
    })
    public void delete(Long hotelId,Long hotelUserId){

      Hotel hotel = this.selectById(hotelId);
      if(Objects.isNull(hotel)||hotel.getIsDelete()){
        throw new BizException(ResultMsg.ERROR_Hotel_NO_EXIST);
      }
      if(!hotel.getHotelUserId().equals(hotelUserId)){
        throw new BizException(ResultMsg.ERROR_DELETE_ERROR);
      }
      hotel.setModifiedOn(new Date());
      hotel.setIsDelete(true);
      hotelRepository.updateById(hotel);

    }


}
