package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.SmsDTO;
import com.qiao.dto.request.CustomerIndentityDTO;
import com.qiao.dto.request.CustomerRoomReqDTO;
import com.qiao.dto.request.CustomerSearchReqDTO;
import com.qiao.dto.request.ReqCustomerImgDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
public class CustomerService extends BaseService{
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerService.class);
    @Resource
    private SendSmsService sendSmsService;

    @Autowired
    private CustomerImgRepository customerImgRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Value("${qiniu.url}")
    private String qiniuUrl;


    /**
     * 根据手机号获取用户是否预订了该家店铺
     * @param customerIndentity
     * @return
     */
    public List<RespCustomerExist> msg(CustomerIndentityDTO customerIndentity) {
        Hotel hotel = hotelRepository.selectById(customerIndentity.getHotelId());
        if(Objects.isNull(hotel)){
            throw new BizException(ResultMsg.ERROR_Hotel_NO_EXIST);
        }
        Calendar currentDate = Calendar.getInstance();//此时打印它获取的是系统当前时间

        SimpleDateFormat sdf =new SimpleDateFormat("HH");//只有时
        SimpleDateFormat sdf2 =new SimpleDateFormat("yyyyMMdd");//只有年月日
        Integer hour=Integer.parseInt(sdf.format(currentDate.getTime()));
        String date="";
        if(hour>=Constant.startTime){
            date=sdf2.format(currentDate.getTime());
        }else if(hour<Constant.endTime){
            currentDate.add(Calendar.DATE, -1);    //得到前一天
            date=sdf2.format(currentDate.getTime());
        }else{
            throw new BizException(ResultMsg.ERROR_In_Time.replace(hotel.getPhone()));
        }
        CustomerSearchReqDTO customerSearchReqDTO = new CustomerSearchReqDTO(customerIndentity.getHotelId(), customerIndentity.getPhone(), date);
        List<Custom> customers =
                customerRepository.selectList(this.buildWrapper(customerSearchReqDTO));

        //用户入住信息是否存在
        if (CollectionUtils.isEmpty(customers)) {
            throw new BizException(ResultMsg.ERROR_Customer_In.replace(hotel.getPhone()));
        }

        return customers.stream().map(key->{
            RespCustomerExist exist=new RespCustomerExist();
            BeanUtils.copyProperties(key,exist);
            return exist;

        }).collect(Collectors.toList());

    }

    /**
     * 用户上传图片
     * @param customerImgs
     * @return
     */
    public RespCustomDTO uploadImg(ReqCustomerImgDTO customerImgs) {

        Custom custom = customerRepository.selectById(customerImgs.getCustomId());
        if(Objects.isNull(custom)){
            throw new BizException(ResultMsg.ERROR_Customer);
        }
        if(StringUtils.isEmpty(customerImgs.getImgs())){
            throw new BizException(ResultMsg.ERROR_REQUEST_INFO);
        }
        //添加图片
        String[] split = customerImgs.getImgs().split(",");
        ArrayList<String> imgs = new ArrayList<>(Arrays.asList(split));
        imgs.forEach(key -> {
            CustomImg img = new CustomImg(customerImgs.getCustomId(),qiniuUrl+key);
            customerImgRepository.insert(img);
        });
        //修改用户入住信息
        custom.setInTime(new Date());
        custom.setIsIn(true);
        custom.updateById();

        //发送短信
        Hotel hotel = hotelRepository.selectById(custom.getHotelId());
        if(hotel.getSendMsg()) {
            String msgModel = hotel.getMsgModel();
            if (StringUtils.isEmpty(msgModel)) {
                msgModel = Constant.msgModel.replace("%hotelName%", hotel.getHotelName())
                        .replace("%roomNum%", custom.getRoomName() + "  " + custom.getRoomNum())
                        .replace("%password%", custom.getRoomPassword())
                        .replace("%phone%", hotel.getPhone())
                        .replace("%address%", hotel.getAddress());
            } else {
                msgModel = msgModel.replace("%roomNum%", custom.getRoomName() + "  " + custom.getRoomNum())
                        .replace("%password%", custom.getRoomPassword());
            }
            //发送短信
            SmsDTO smsDTO = new SmsDTO(custom.getCustomerPhone(), msgModel, hotel.getHotelName());
            if (sendSmsService.send(smsDTO)) {
                LOGGER.info("【{}】-【{}】请求发送短信内容【{}】,成功", smsDTO.getSendFrom(), smsDTO.getPhone(), smsDTO.getContent());
                custom.setIsSendMsg(true);
                custom.setMsgDetail(msgModel);
            } else {
                LOGGER.error("【{}】-【{}】请求发送短信内容【{}】,失败", smsDTO.getSendFrom(), smsDTO.getPhone(), smsDTO.getContent());
                custom.setIsSendMsg(false);
                custom.setMsgDetail("发送失败");
            }
        }
        custom.updateById();
        RespCustomDTO dto = new RespCustomDTO();
        BeanUtils.copyProperties(custom, dto);
        return dto;
    }

    /**
     * 获取用户上传图片
     * @param customId
     * @return
     */
    public List<CustomImg> getImgs(Long customId){
        EntityWrapper<CustomImg> wrapper = buildWrapper(customId);
        List<CustomImg> customImgs = customerImgRepository.selectList(wrapper);
        return customImgs;
    }

    /**
     * 获取用户上传图片
     * @param customId
     * @return
     */
    public List<String> getImgIds(Long customId){
        EntityWrapper<CustomImg> wrapper = buildWrapper(customId);
        List<CustomImg> customImgs = customerImgRepository.selectList(wrapper);
        if(CollectionUtils.isEmpty(customImgs)){
            return new ArrayList<>();
        }
        return customImgs.stream().map(CustomImg::getImg).collect(Collectors.toList());
    }

   /**
     * 获取用户信息
     * @param customId
     * @return
     */
    public RespCustomDTO detail(Long customId){
        Custom custom = customerRepository.selectById(customId);
        if(Objects.isNull(custom)||custom.getIsDelete()){
            throw new BizException(ResultMsg.ERROR_Customer_Not_Exist);
        }
        RespCustomDTO dto = new RespCustomDTO();
        BeanUtils.copyProperties(custom, dto);
        return dto;
    }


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
        CustomerSearchReqDTO search = new CustomerSearchReqDTO(customerRoom.getOrderDate(),customerRoom.getRoomId());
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
        custom.setInTime(null);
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
        if(!customerRoom.getRoomId().equals(custom.getRoomId())||!customerRoom.getOrderDate().equals(custom.getOrderDate())){

            Room room = roomRepository.selectById(customerRoom.getRoomId());
            if(Objects.isNull(room)){
                throw new BizException(ResultMsg.ERROR_Room_NO_EXIST);
            }
            CustomerSearchReqDTO search = new CustomerSearchReqDTO(customerRoom.getOrderDate(),customerRoom.getRoomId());
            EntityWrapper<Custom> wrapper = this.buildWrapper(search);
            Integer count = customerRepository.selectCount(wrapper);
            if (!Objects.isNull(count) && count > 0 ){
                throw new BizException(ResultMsg.ERROR_Room_In);
            }
            custom.setRoom(room);
        }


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
        wrapper.orderBy("order_date",false);
        wrapper.orderBy("room_num");

        return customers(wrapper);
    }

    private List<RespCustomDTO> customers(EntityWrapper<Custom> wrapper){
        wrapper.orderBy("order_date",false);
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
