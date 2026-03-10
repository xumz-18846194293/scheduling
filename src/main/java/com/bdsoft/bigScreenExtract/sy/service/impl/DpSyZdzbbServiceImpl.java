package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyZdzbb;
import com.bdsoft.bigScreenExtract.sy.service.DpSyZdzbbService;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyZdzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSyZdzbbServiceImpl extends ServiceImpl<DpSyZdzbbMapper, DpSyZdzbb>
    implements DpSyZdzbbService{

    @Autowired
    private DpSyZdzbbService dpSyZdzbbService;

    @Autowired
    private DpSyZdzbbMapper dpSyZdzbbMapper;

    @Override
    public void deleteSyZdzd() {
        //清空表格
        dpSyZdzbbMapper.deleteSyZdzd();

    }

    @Override
    public void getSetSyZdZD() {
        //先删除数据
        dpSyZdzbbService.deleteSyZdzd();
        //获取插入支队信息
        dpSyZdzbbMapper.getSetSyZdZD();
        //更新考试通过人数-演示数据
        dpSyZdzbbMapper.updateKstgrs();
        //更新参加考试人数-演示数据
        dpSyZdzbbMapper.updateCjksrs();
    }
}




