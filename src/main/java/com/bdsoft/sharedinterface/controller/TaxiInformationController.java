package com.bdsoft.sharedinterface.controller;

import cn.hutool.core.util.StrUtil;
import com.bdsoft.sharedinterface.service.AfabCzPersonPhotoService;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 描述
 * @ author 刘雨晨
 * @ version 1.0
 * @ date 2022/03/09 09:53:36
 */
@RestController
@RequestMapping("/api/sharedinterface/taxiInformation")
public class TaxiInformationController {

    @Resource
    private AfabCzPersonPhotoService afabCzPersonPhotoService;

    /**
     * 查询巡游车从业人员照片根据身份证号
     * @param idCard
     * @return
     */
    @GetMapping("/getPhotoById")
    public ResultData getPhotoById(String idCard){
        try {
            return afabCzPersonPhotoService.getPhotoById(idCard);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData().ResultErroData(e.getMessage());
        }
    }
}
