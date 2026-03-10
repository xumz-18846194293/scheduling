package com.bdsoft.bigScreenExtract.fzjd.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.common.utils.BigScreenCommonUtil;
import com.bdsoft.bigScreenExtract.fzjd.DO.Bmxxb;
import com.bdsoft.bigScreenExtract.fzjd.constants.DpFzjdConstant;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.bdsoft.bigScreenExtract.fzjd.enums.DpFzjdNzbbEnums;
import com.bdsoft.bigScreenExtract.fzjd.service.DpFzjdNzbbService;
import com.bdsoft.bigScreenExtract.fzjd.mapper.DpFzjdNzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZBB(大屏-法治监督-年指标表)】的数据库操作Service实现
* @createDate 2022-05-31 09:07:06
*/
@Service
@DS("slave_1")
public class DpFzjdNzbbServiceImpl extends ServiceImpl<DpFzjdNzbbMapper, DpFzjdNzbb>
    implements DpFzjdNzbbService{

    @Autowired
    private DpFzjdNzbbMapper dpFzjdNzbbMapper;

    /**
     * 查询抽取大屏年指标表
     * @Author: wzk
     * @Date: 2022-5-31 9:37
     * @return: java.util.List<com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb>
     **/
    @Override
    public List<DpFzjdNzbb> getDpFzjdNzbbData() {
        Calendar calendar = Calendar.getInstance();
        //获取当前年
        Integer year = calendar.get(Calendar.YEAR);
        List<DpFzjdNzbb> dpFzjdNzbbList = new ArrayList<>();
        DpFzjdNzbb dpFzjdNzbb;
        // 查询最近三年的年指标数据
        for (int i = 0; i < DpFzjdConstant.LASTED_YEAR_NUM; i++){
            dpFzjdNzbb = dpFzjdNzbbMapper.getDpFzjdNzbbData(year-i);
            // 大屏年指标表标准指标数据set
            makeUpBasicData(dpFzjdNzbb);
            dpFzjdNzbbList.add(dpFzjdNzbb);
        }
        return dpFzjdNzbbList;
    }

    /**
     * 大屏年指标表数据抽取
     * @Author: wzk
     * @Date: 2022-5-31 14:06
     * @Param: []
     * @return: void
     **/
    @Override
    public void extractDpNzbbData() {
        //先处理前置机部门信息,处理支队ID
        syncBmxxData();
        LambdaQueryWrapper<DpFzjdNzbb> lambdaQueryWrapper = Wrappers.lambdaQuery(DpFzjdNzbb.class);
        // 获取需要更新的年份
        List<Integer> yearList = BigScreenCommonUtil.getUpdateYears();
        lambdaQueryWrapper.in(DpFzjdNzbb::getNf, yearList);
        // 删除最近几年的指标数据
        dpFzjdNzbbMapper.delete(lambdaQueryWrapper);
        List<DpFzjdNzbb> dpFzjdNzbbList = getDpFzjdNzbbData();
        // 查询最新统计的几年指标数据
        saveBatch(dpFzjdNzbbList);
    }

    /**
     * 先处理前置机部门信息,处理支队ID
     */
    private void syncBmxxData() {
        dpFzjdNzbbMapper.qzjBmxxbHandler();
    }


    /**
     * 大屏年指标表标准指标数据set
     * @Author: wzk
     * @Date: 2022-5-31 13:59
     * @Param: [dpFzjdNzbb]
     * @return: void
     **/
    private void makeUpBasicData(DpFzjdNzbb dpFzjdNzbb) {
        dpFzjdNzbb.setAlzfgwbzy(DpFzjdNzbbEnums.ALZFGWBZY.getValue());
        dpFzjdNzbb.setAlzfgwbze(DpFzjdNzbbEnums.ALZFGWBZE.getValue());
        dpFzjdNzbb.setAlzfgwbzs(DpFzjdNzbbEnums.ALZFGWBZS.getValue());
        dpFzjdNzbb.setAgrybzy(DpFzjdNzbbEnums.AGRYBZY.getValue());
        dpFzjdNzbb.setAgrybze(DpFzjdNzbbEnums.AGRYBZE.getValue());
        dpFzjdNzbb.setAgrjbzy(DpFzjdNzbbEnums.AGRJBZY.getValue());
        dpFzjdNzbb.setAgrjbze(DpFzjdNzbbEnums.AGRJBZE.getValue());
        dpFzjdNzbb.setZfzgksbzy(DpFzjdNzbbEnums.ZFZGKSBZY.getValue());
        dpFzjdNzbb.setZfzgksbze(DpFzjdNzbbEnums.ZFZGKSBZE.getValue());
        dpFzjdNzbb.setZfzgksbzs(DpFzjdNzbbEnums.ZFZGKSBZS.getValue());
        dpFzjdNzbb.setZfkszfzdbzy(DpFzjdNzbbEnums.ZFKSZFZDBZY.getValue());
        dpFzjdNzbb.setZfkszfzdbze(DpFzjdNzbbEnums.ZFKSZFZDBZE.getValue());
        dpFzjdNzbb.setZfksjtysbbzy(DpFzjdNzbbEnums.ZFKSJTYSBBZY.getValue());
        dpFzjdNzbb.setZfksjtysbbze(DpFzjdNzbbEnums.ZFKSJTYSBBZE.getValue());
        dpFzjdNzbb.setZfksszfbzy(DpFzjdNzbbEnums.ZFKSSZFBZY.getValue());
        dpFzjdNzbb.setZfksszfbze(DpFzjdNzbbEnums.ZFKSSZFBZE.getValue());
        dpFzjdNzbb.setZfkssjtwbzy(DpFzjdNzbbEnums.ZFKSSJTWBZY.getValue());
        dpFzjdNzbb.setZfkssjtwbze(DpFzjdNzbbEnums.ZFKSSJTWBZE.getValue());
        dpFzjdNzbb.setWfxwbzy(DpFzjdNzbbEnums.WFXWBZY.getValue());
        dpFzjdNzbb.setWfxwbze(DpFzjdNzbbEnums.WFXWBZE.getValue());
        dpFzjdNzbb.setWfxwbzs(DpFzjdNzbbEnums.WFXWBZS.getValue());
        dpFzjdNzbb.setSxysbzy(DpFzjdNzbbEnums.SXYSBZY.getValue());
        dpFzjdNzbb.setAjpczfzdbzy(DpFzjdNzbbEnums.AJPCZFZDBZY.getValue());
        dpFzjdNzbb.setAjpczfzdbze(DpFzjdNzbbEnums.AJPCZFZDBZE.getValue());
        dpFzjdNzbb.setAjpcjtysbbzy(DpFzjdNzbbEnums.AJPCJTYSBBZY.getValue());
        dpFzjdNzbb.setAjpcjtysbbze(DpFzjdNzbbEnums.AJPCJTYSBBZE.getValue());
        dpFzjdNzbb.setAjpcszfbzy(DpFzjdNzbbEnums.AJPCSZFBZY.getValue());
        dpFzjdNzbb.setAjpcszfbze(DpFzjdNzbbEnums.AJPCSZFBZE.getValue());
        dpFzjdNzbb.setAjpcsjtwbzy(DpFzjdNzbbEnums.AJPCSJTWBZY.getValue());
        dpFzjdNzbb.setAjpcsjtwbze(DpFzjdNzbbEnums.AJPCSJTWBZE.getValue());
        dpFzjdNzbb.setCjsj(new Date());
    }
}




