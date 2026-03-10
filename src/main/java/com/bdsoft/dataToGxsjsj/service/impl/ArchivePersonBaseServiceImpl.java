package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonBase;
import com.bdsoft.dataToGxsjsj.mapper.ArchivePersonBaseMapper;
import com.bdsoft.dataToGxsjsj.service.ArchivePersonBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DS("slave_4")
public class ArchivePersonBaseServiceImpl extends ServiceImpl<ArchivePersonBaseMapper, ArchivePersonBase> 
    implements ArchivePersonBaseService {

    @Override
    @Transactional
    public void pushPeopleBaseInfo() {
        // 先清空表数据
        this.baseMapper.delete(null);
        
        // 按行业类型分别插入数据
        this.baseMapper.pushXyPeopleBaseInfo();  // 巡游人员
        this.baseMapper.pushWyPeopleBaseInfo();  // 网约人员
        this.baseMapper.pushJpPeopleBaseInfo();  // 驾培人员
        this.baseMapper.pushKyPeopleBaseInfo();  // 客运人员
        this.baseMapper.pushHyPeopleBaseInfo();  // 货运人员
        
        // 更新货运人员信息
        this.baseMapper.updateHyPeopleInfo();
    }
}