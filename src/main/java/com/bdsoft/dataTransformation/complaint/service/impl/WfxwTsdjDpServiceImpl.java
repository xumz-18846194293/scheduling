package com.bdsoft.dataTransformation.complaint.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.complaint.entity.Wfxw;
import com.bdsoft.dataTransformation.complaint.entity.WfxwTsdjDp;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdjQzj;
import com.bdsoft.dataTransformation.complaint.service.WfxwService;
import com.bdsoft.dataTransformation.complaint.service.WfxwTsdjDpService;
import com.bdsoft.dataTransformation.complaint.mapper.WfxwTsdjDpMapper;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.AccessType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author Administrator
* @description 针对表【WFXW_TSDJ_DP】的数据库操作Service实现
* @createDate 2022-11-28 14:23:36
*/
@Service
@DS("slave_1")
public class WfxwTsdjDpServiceImpl extends ServiceImpl<WfxwTsdjDpMapper, WfxwTsdjDp>
    implements WfxwTsdjDpService{

    @Autowired
    private ZfxwTsdjService zfxwTsdjService;

    @Autowired
    private WfxwService wfxwService;

    /**
     * 全量同步数据
     */
    @Override
    public void setWfxwTsdjb() {
        List<WfxwTsdjDp> wfxwTsdjDpList = this.list();
        setWfxwTsdjbList(wfxwTsdjDpList);
    }

    /**
     * 定时同步数据
     */
    @Override
    public void setWfxwTsdjbEveryDay() {
        LambdaQueryWrapper<WfxwTsdjDp> wrapper = Wrappers.lambdaQuery();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.add(Calendar.DATE, -3);
        //当天0点
        wrapper.ge(WfxwTsdjDp::getDjrq, DateUtil.formatDateTime(calendar.getTime()).replace("-","")
                .replace(" ","")
                .replace(":",""));
        calendar.add(Calendar.DATE, 1);
        //第二天0点
        wrapper.le(WfxwTsdjDp::getDjrq, DateUtil.formatDateTime(calendar.getTime()).replace("-","")
                .replace(" ","")
                .replace(":",""));
        List<WfxwTsdjDp> tsdjQzjList = this.list(wrapper);
        setWfxwTsdjbList(tsdjQzjList);
    }

    /**
     * 前置机投诉数据融合入库
     * @param wfxwTsdjDpList
     */
    public void setWfxwTsdjbList(List<WfxwTsdjDp> wfxwTsdjDpList) {
        List<ZfxwTsdj> zfxwTsdjList = BeanUtil.copyToList(wfxwTsdjDpList, ZfxwTsdj.class, null);
        //处理ZTBM状态字段，违法行为
        handleZtbm(zfxwTsdjList);
        zfxwTsdjService.deleteAndSaveDataOld(zfxwTsdjList);
    }

    private void handleZtbm(List<ZfxwTsdj> zfxwTsdjList) {
        //违法行为
        List<Wfxw> wfxwList = wfxwService.list();
        zfxwTsdjList.stream().forEach(zfxwTsdj -> {
            //违法行为处理
            if(StrUtil.isNotEmpty(zfxwTsdj.getWzxw())) {
                for(Wfxw wfxw : wfxwList) {
                    if(wfxw.getLbbm().equals(zfxwTsdj.getWzxw())) {
                        zfxwTsdj.setWzxw(wfxw.getLbmc());
                    }
                }
            }
            //状态编码处理
            if(StrUtil.isNotEmpty(zfxwTsdj.getZtbm())) {
                switch (zfxwTsdj.getZtbm()) {
                    case "JS" : {
                        zfxwTsdj.setZtbm("JS");
                        zfxwTsdj.setZt("接收");
                    }
                    case "JS,CB" : {
                        zfxwTsdj.setZtbm("CB");
                        zfxwTsdj.setZt("承办");
                    }
                    case "JS,CB,BJ" : {
                        zfxwTsdj.setZtbm("BJ");
                        zfxwTsdj.setZt("办结");
                    }
                    case "TH" : {
                        zfxwTsdj.setZtbm("TH");
                        zfxwTsdj.setZt("退回");
                    }
                }
            }
        });
    }
}




