package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.SmsDTO;
import com.qiao.dto.request.*;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.dto.response.RespHotelDTO;
import com.qiao.exception.BizException;
import com.qiao.model.Custom;
import com.qiao.model.CustomImg;
import com.qiao.model.Hotel;
import com.qiao.model.Room;
import com.qiao.repository.CustomerImgRepository;
import com.qiao.repository.CustomerRepository;
import com.qiao.repository.HotelRepository;
import com.qiao.repository.RoomRepository;
import com.qiao.util.Constant;
import com.qiao.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by qiao
 */
@Service
@Transactional
public class HotelService extends BaseService{

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private HotelRepository hotelRepository;


    /**
     * 商家添加用户信息
     * @param customerRoom
     * @return
     */
    public void insert(CustomerRoomReqDTO customerRoom) {
        Room room = roomRepository.selectById(customerRoom.getRoomId());
        if (Objects.isNull(room) ) {
            throw new BizException(ResultMsg.ERROR_Room_NO_EXIST);
        }
        CustomerSearchReqDTO search = new CustomerSearchReqDTO(customerRoom.getRoomId(), customerRoom.getOrderDate());
        EntityWrapper<Custom> wrapper = this.buildWrapper(search);
        Integer count = customerRepository.selectCount(wrapper);
        if (!Objects.isNull(count) && count > 0 ){
            throw new BizException(ResultMsg.ERROR_Room_In);
        }

        Custom custom=new Custom(room);
        custom.setRoomPassword(customerRoom.getRoomPassword());
        custom.setCustomerName(customerRoom.getCustomerName());
        custom.setCustomerPhone(customerRoom.getCustomerPhone());
        custom.setOrderDate(customerRoom.getOrderDate());
        custom.setCreatedOn(new Date());
        customerRepository.insert(custom);
    }

    /**
     * 修改用户信息
     * @param customerRoom
     */
    public void update(CustomerRoomReqDTO customerRoom) {
        Custom custom = customerRepository.selectById(customerRoom.getCustomId());
        if(Objects.isNull(custom)||custom.getIsDelete()){
            throw new BizException(ResultMsg.ERROR_Customer_Not_Exist);
        }
        if(custom.getIsIn()){
            throw new BizException(ResultMsg.ERROR_Customer_IN);
        }
        Room room = roomRepository.selectById(customerRoom.getRoomId());
        if(Objects.isNull(room)){
            throw new BizException(ResultMsg.ERROR_Room_NO_EXIST);
        }
        custom.setRoom(room);
        custom.setRoomPassword(customerRoom.getRoomPassword());
        custom.setCustomerName(customerRoom.getCustomerName());
        custom.setCustomerPhone(customerRoom.getCustomerPhone());
        custom.setOrderDate(customerRoom.getOrderDate());
        custom.setModifiedOn(new Date());
        customerRepository.updateById(custom);

    }
  /**
     * 删除用户信息
     */
    public void removeCustomer(Long id) {
        Custom custom = customerRepository.selectById(id);
        if(Objects.isNull(custom)||custom.getIsDelete()){
            throw new BizException(ResultMsg.ERROR_Customer_Not_Exist);
        }
        if(custom.getIsIn()){
            throw new BizException(ResultMsg.ERROR_Customer_IN);
        }
        custom.setIsDelete(true);
        customerRepository.updateById(custom);

    }

    /**
     * 获取商铺信息
     * @param hotelUserId
     * @return
     */

    public List<RespHotelDTO> getHotels(Long hotelUserId) {
        EntityWrapper<Hotel> wrapper = this.buildWrapper(new HotelSearchReqDTO(hotelUserId));
        List<Hotel> hotels = hotelRepository.selectList(wrapper);
         if(CollectionUtils.isEmpty(hotels)){
             return new ArrayList<>();
         }
         return hotels.stream().map(key->{
             RespHotelDTO dto=new RespHotelDTO();
             BeanUtils.copyProperties(key,dto);
             return dto;
         }).collect(Collectors.toList());
    }
    /**
     * 获取商铺id
     *
     * @param hotelUserId
     * @return
     */
    public List<Long> getHotelIds(Long hotelUserId) {
        EntityWrapper<Hotel> wrapper = this.buildWrapper(new HotelSearchReqDTO(hotelUserId));
        List<Hotel> hotels = hotelRepository.selectList(wrapper);
         if(CollectionUtils.isEmpty(hotels)){
             return new ArrayList<>();
         }
         return hotels.stream().map(Hotel::getHotelId).collect(Collectors.toList());
    }
    /**
     * 商家获取用户信息
     * @param hotelId
     * @return
     */
    public List<RespCustomDTO> customers(Long hotelId,String orderDate){
        EntityWrapper<Custom> wrapper = this.buildWrapper(new CustomerSearchReqDTO(hotelId, orderDate));
        return customers(wrapper);

    }
    /**
     * 商家获取用户信息
     * @param hotelIds
     * @return
     */
    public List<RespCustomDTO> customers(List<Long> hotelIds,String orderDate){
        EntityWrapper<Custom> wrapper = this.buildWrapper(new CustomerSearchReqDTO(hotelIds, orderDate));
        return customers(wrapper);
    }

    private List<RespCustomDTO> customers(EntityWrapper<Custom> wrapper){
        wrapper.orderBy("room_num");
        List<Custom> customs = customerRepository.selectList(wrapper);
        if(CollectionUtils.isEmpty(customs)){
            return new ArrayList<>();
        }
        return customs.stream().map(key->{
            RespCustomDTO dto=new RespCustomDTO();
            BeanUtils.copyProperties(key,dto);
            return dto;
        }).collect(Collectors.toList());
    }



}
