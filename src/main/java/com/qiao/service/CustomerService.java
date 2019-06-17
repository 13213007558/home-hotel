package com.qiao.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qiao.dto.ResultMsg;
import com.qiao.dto.SmsDTO;
import com.qiao.dto.request.CustomerIndentityDTO;
import com.qiao.dto.request.CustomerSearchReqDTO;
import com.qiao.dto.request.ReqCustomerImgDTO;
import com.qiao.dto.response.RespCustomDTO;
import com.qiao.dto.response.RespCustomerExist;
import com.qiao.exception.BizException;
import com.qiao.model.Custom;
import com.qiao.model.CustomImg;
import com.qiao.model.Hotel;
import com.qiao.repository.CustomerImgRepository;
import com.qiao.repository.CustomerRepository;
import com.qiao.repository.HotelRepository;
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


}
