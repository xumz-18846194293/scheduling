package com.bdsoft.bigScreenExtract.fzjd.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.common.utils.BigScreenCommonUtil;
import com.bdsoft.bigScreenExtract.fzjd.constants.DpFzjdConstant;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb;
import com.bdsoft.bigScreenExtract.fzjd.service.DpFzjdNzdzbbService;
import com.bdsoft.bigScreenExtract.fzjd.mapper.DpFzjdNzdzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZDZBB(大屏-数据资源-年指标表)】的数据库操作Service实现
* @createDate 2022-05-31 19:35:55
*/
@Service
@DS("slave_1")
public class DpFzjdNzdzbbServiceImpl extends ServiceImpl<DpFzjdNzdzbbMapper, DpFzjdNzdzbb>
    implements DpFzjdNzdzbbService{

    @Autowired
    private DpFzjdNzdzbbMapper dpFzjdNzdzbbMapper;

    @Override
    public void extractDpNzdzbbData() {
        LambdaQueryWrapper<DpFzjdNzdzbb> lambdaQueryWrapper = Wrappers.lambdaQuery(DpFzjdNzdzbb.class);
        // 获取需要更新的年份
        List<Integer> yearList = BigScreenCommonUtil.getUpdateYears();
        // 获取所有支队
        List<String> zdIdList = dpFzjdNzdzbbMapper.getZdIdList();
        // 匹配所有需要更新的数据，支队和年份
        lambdaQueryWrapper.in(DpFzjdNzdzbb::getNf, yearList).in(DpFzjdNzdzbb::getZdid, zdIdList);
        // 先删除
        dpFzjdNzdzbbMapper.delete(lambdaQueryWrapper);
        // 然后查询最新的数据
        List<DpFzjdNzdzbb> dpFzjdNzdzbbList = getDpFzjdNzdzbbData();
        // 在插入最新的数据
        saveBatch(dpFzjdNzdzbbList);
    }

    /**
     * 查询法治监督年支队数据
     * @Author: wzk
     * @Date: 2022-6-1 9:25
     * @Param: []
     * @return: java.util.List<com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb>
     **/
    @Override
    public List<DpFzjdNzdzbb> getDpFzjdNzdzbbData() {
// 然后查询最新的数据
        List<DpFzjdNzdzbb> dpFzjdNzdzbbList = new ArrayList<>();
        List<DpFzjdNzdzbb> resultList;
        Calendar calendar = Calendar.getInstance();
        //获取当前年
        Integer year = calendar.get(Calendar.YEAR);
        // 查询最近三年的年指标数据
        for (int i = 0; i < DpFzjdConstant.LASTED_YEAR_NUM; i++){
            resultList = dpFzjdNzdzbbMapper.getDpNzdzbbData(year-i);
            dpFzjdNzdzbbList.addAll(resultList);
        }
        return dpFzjdNzdzbbList;
    }


}




