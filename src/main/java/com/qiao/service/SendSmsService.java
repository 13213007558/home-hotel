package com.qiao.service;

import com.qiao.dto.SmsDTO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SendSmsService {
    @Resource
    private SubmailSmsService submailSmsService;

    public boolean send(SmsDTO smsDTO) {
        //submail短信。。。。
        return submailSmsService.send(smsDTO.getPhone(), smsDTO.getContent());
        //下面可以继续别的短信的代码
    }

}
