package com.bdsoft.bigScreenExtract.sjzy.service;

import com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Administrator
* @description 针对表【DP_SJZY_NZBB(大屏-数据资源-年指标表)】的数据库操作Service
* @createDate 2022-06-02 10:09:01
*/
public interface DpSjzyNzbbService extends IService<DpSjzyNzbb> {

    /**
     * 大屏数据资源年指标表数据抽取
     * @Author: wzk
     * @Date: 2022-6-8 17:45
     * @return: void
     **/
    void extractDpSjzyNzbbData();
}
