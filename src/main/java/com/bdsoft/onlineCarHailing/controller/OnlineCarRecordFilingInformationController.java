package com.bdsoft.onlineCarHailing.controller;


import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
import com.bdsoft.onlineCarHailing.entity.OnlineCarRecordFilingInformation;
import com.bdsoft.onlineCarHailing.model.OnlineCarRecordFilingInformationModel;
import com.bdsoft.onlineCarHailing.service.IOnlineCarRecordFilingInformationService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.log4j.Log4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 网约车人车备案信息表 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2026-01-12
 */
@RestController
@RequestMapping("/onlineCarRecordFilingInfo")
@Log4j
public class OnlineCarRecordFilingInformationController {

    @Resource
    private IOnlineCarRecordFilingInformationService iOnlineCarRecordFilingInformationService;

    /**
     * 获取网约车备案信息数据总数
     * @param state
     * @return
     */
    @GetMapping("/getCount")
    public ResultData starTask(String state){
        try {
            QueryWrapper<OnlineCarRecordFilingInformation> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("IS_EXPIRED",0);
            int count = iOnlineCarRecordFilingInformationService.count(queryWrapper);
            log.info("网约车人车备案信息表 总记录数："+count);
            return new ResultData(count);
        }catch (Exception e){
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL,e.getMessage());
        }
    }

    /**
     * 网约车备案信息推送接口
     * @param carRecordFilingnModel
     * @return
     */
    @PostMapping("/receive")
    public ResultData receive(@RequestBody OnlineCarRecordFilingInformationModel carRecordFilingnModel){
        try {
            return iOnlineCarRecordFilingInformationService.receive(carRecordFilingnModel);
        }catch (Exception e){
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL,e.getMessage());
        }
    }
}
