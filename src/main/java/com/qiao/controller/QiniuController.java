package com.qiao.controller;

import com.qiao.config.QiniuConfig;
import com.qiao.dto.QiniuUpTokenDTO;
import com.qiao.dto.ResultData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class QiniuController {

    @Autowired
    private QiniuConfig qiniuConfig;


    @GetMapping("/common/qiniu/{bucket}/uptoken")
    public ResultData<QiniuUpTokenDTO> getToken(@PathVariable String bucket) {
        String upToken = qiniuConfig.getUpToken(bucket);
        return ResultData.ok(new QiniuUpTokenDTO(upToken));
    }

    @PostMapping("/common/qiniu/uptoken")
    public ResultData<QiniuUpTokenDTO> getTokenPost(@RequestParam(name = "bucket") String bucket) {
        String upToken = qiniuConfig.getUpToken(bucket);
        return ResultData.ok(new QiniuUpTokenDTO(upToken));
    }

}
