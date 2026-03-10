package com.bdsoft.bigScreenExtract.sjzy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb;
import com.bdsoft.bigScreenExtract.sjzy.service.DpSjzyNzbbService;
import com.bdsoft.bigScreenExtract.sjzy.mapper.DpSjzyNzbbMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;

/**
* @author Administrator
* @description 针对表【DP_SJZY_NZBB(大屏-数据资源-年指标表)】的数据库操作Service实现
* @createDate 2022-06-02 10:09:01
*/
@Service
@DS("slave_1")
@Slf4j
public class DpSjzyNzbbServiceImpl extends ServiceImpl<DpSjzyNzbbMapper, DpSjzyNzbb>
    implements DpSjzyNzbbService{

    /**
     * 大屏数据资源年指标表数据抽取
     * @Author: wzk
     * @Date: 2022-6-8 17:45
     * @return: void
     **/
    @Override
    public void extractDpSjzyNzbbData() {
        //获取当前年
        int year = Calendar.getInstance().get(Calendar.YEAR);
        LambdaQueryWrapper<DpSjzyNzbb> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DpSjzyNzbb::getNf, String.valueOf(year));
        List<DpSjzyNzbb> dpSjzyNzbbList = baseMapper.selectList(wrapper);
        if (dpSjzyNzbbList != null && dpSjzyNzbbList.size() > 1) {
            throw new RuntimeException("当年的数据超过1条！");
        }
        //查询最新的
        assert dpSjzyNzbbList != null;
        //调用内部系统表格数据统计的存储过程
        log.info("调用内部系统表格数据统计的存储过程");
        baseMapper.extractNbxtStat();
        //调用外部系统表格数据统计的存储过程
        log.info("调用外部系统表格数据统计的存储过程");
        baseMapper.extractWbxtStat();
        //调用业务数据库表格统计的存储过程
        log.info("调用业务数据库表格统计的存储过程");
        baseMapper.extractYwsjcStat();
        //调用支撑数据库表格统计的存储过程
        log.info("调用支撑数据库表格统计的存储过程");
        baseMapper.extractZcsjtStat();
        //调用对内共享库表格统计的存储过程
        log.info("调用对内共享库表格统计的存储过程");
        baseMapper.extractDngxkStat();
        //调用基础数据库表格统计的存储过程
        log.info("调用基础数据库表格统计的存储过程");
        baseMapper.extractJcsjkStat();
        //调用整体指标统计的存储过程
        log.info("调用整体指标统计的存储过程");
        DpSjzyNzbb dpSjzyNzbb = baseMapper.extractSjzyStat();
        DpSjzyNzbb dpSjzyNzbbOld = dpSjzyNzbbList.isEmpty() ? null : dpSjzyNzbbList.get(0);
        //数据汇聚数据总量较昨日新增
        dpSjzyNzbb.setSjhjsjzljzrzl((dpSjzyNzbb.getSjhjsjzl() == null ? 0 : dpSjzyNzbb.getSjhjsjzl()) - (dpSjzyNzbbOld == null || dpSjzyNzbbOld.getSjhjsjzl() == null ? 0 :dpSjzyNzbbOld.getSjhjsjzl()));
        //数据共享总量较昨日新增
        dpSjzyNzbb.setSjgxzljzrzl((dpSjzyNzbb.getSjgxzl() == null ? 0 : dpSjzyNzbb.getSjgxzl()) - (dpSjzyNzbbOld == null || dpSjzyNzbbOld.getSjgxzl() == null ?  0 :dpSjzyNzbbOld.getSjgxzl()));
        //内部系统数据条数较昨日增量
        dpSjzyNzbb.setNbxtsjtsjzrzl((dpSjzyNzbb.getNbxtsjts() == null ? 0 : dpSjzyNzbb.getNbxtsjts()) - (dpSjzyNzbbOld == null || dpSjzyNzbbOld.getNbxtsjts() == null ? 0 : dpSjzyNzbbOld.getNbxtsjts()));
        //外部系统数据条数较昨日增量
        dpSjzyNzbb.setWbxtsjtsjzrzl((dpSjzyNzbb.getWbxtsjts() == null ? 0 : dpSjzyNzbb.getWbxtsjts()) - (dpSjzyNzbbOld == null || dpSjzyNzbbOld.getWbxtsjts() == null ? 0 :dpSjzyNzbbOld.getWbxtsjts()));
        //删除老数据
        if (dpSjzyNzbbOld != null) {
            baseMapper.deleteById(dpSjzyNzbbOld.getId());
        }
        Calendar calendar = Calendar.getInstance();
        dpSjzyNzbb.setNf(String.valueOf(calendar.get(Calendar.YEAR)));
        System.out.println("-----------年份"+ dpSjzyNzbb.getNf() +"---------");
        //插入新数据
        baseMapper.insert(dpSjzyNzbb);
    }
}




