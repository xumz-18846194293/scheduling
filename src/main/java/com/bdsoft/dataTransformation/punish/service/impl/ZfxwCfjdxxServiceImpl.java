package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.document.entity.ZfwsQlgzs;
import com.bdsoft.dataTransformation.document.service.IZfwsQlgzsService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;
import com.bdsoft.dataTransformation.punish.mapper.ZfxwCfjdxxMapper;
import com.bdsoft.dataTransformation.punish.service.IZfxwCfjdxxService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 执法行为_处罚决定信息 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
@Service
@DS("slave_1")
public class ZfxwCfjdxxServiceImpl extends ServiceImpl<ZfxwCfjdxxMapper, ZfxwCfjdxx> implements IZfxwCfjdxxService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfxwCfjdxxService iZfxwCfjdxxService;
    @Autowired
    private ISysLogService iSysLogService;
    //入库立案信息表数据
    @Override
    public void setZfxwCfjdxxData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库立案信息表数据");
        log.setInterfaceNameUrl("/zfxwCfjdxx/setZfxwCfjdxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<ZfxwCfjdxx> zfwsQlgzsData = frontService.getZfxwCfjdxxData();
        Console.log("——导入处罚信息——处罚决定信息表数据信息——准备入库数据量" + zfwsQlgzsData.size());
        //保存或更新到数据库
        Boolean result = true;
        if (zfwsQlgzsData.size()==0){
            result=false;
            log.setContent("暂无数据");
            log.setDataCount(0);
            log.setCode(ResultEnum.SUCCESS.getCode());
            System.out.println("暂无数据");
            return;
        }
        if (result) {
            result = iZfxwCfjdxxService.saveOrUpdateBatch(zfwsQlgzsData, zfwsQlgzsData.size());
            Console.log("——导入处罚信息——处罚决定信息表数据信息——已导入数据" + zfwsQlgzsData.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
        }
        if (result) {
            Console.log("——导入处罚信息——处罚决定信息表数据信息——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(zfwsQlgzsData.size());
            log.setCode(ResultEnum.SUCCESS.getCode());

        } else {
            Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setEndTime(new Date());
        log.setCreateTime(new Date());
        iSysLogService.save(log);
    }
}
