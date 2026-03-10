package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonPermit;
import com.bdsoft.dataToGxsjsj.mapper.ArchivePersonPermitMapper;
import com.bdsoft.dataToGxsjsj.service.ArchivePersonPermitService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DS("slave_4")
public class ArchivePersonPermitServiceImpl extends ServiceImpl<ArchivePersonPermitMapper, ArchivePersonPermit> 
    implements ArchivePersonPermitService {

    @Override
    @Transactional
    public void pushPeopleLicenseInfo() {
        // 先清空表数据
        this.baseMapper.delete(null);
        
        // 按行业类型分别插入数据
        this.baseMapper.pushXyPeoplePermitInfo();  // 巡游人员许可
        this.baseMapper.pushWyPeoplePermitInfo();  // 网约人员许可
        this.baseMapper.pushHyPeoplePermitInfo();  // 货运人员许可
        this.baseMapper.pushKyPeoplePermitInfo();  // 客运人员许可
        this.baseMapper.pushJpPeoplePermitInfo();  // 驾培人员许可
        this.baseMapper.pushWxPeoplePermitInfo();  // 维修人员许可
    }
}