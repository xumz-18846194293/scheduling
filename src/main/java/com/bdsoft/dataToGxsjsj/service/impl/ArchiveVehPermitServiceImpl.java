package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehPermit;
import com.bdsoft.dataToGxsjsj.mapper.ArchiveVehPermitMapper;
import com.bdsoft.dataToGxsjsj.service.ArchiveVehPermitService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DS("slave_4")
public class ArchiveVehPermitServiceImpl extends ServiceImpl<ArchiveVehPermitMapper, ArchiveVehPermit> 
    implements ArchiveVehPermitService {

    @Override
    @Transactional
    public void pushClLicenseInfo() {
        // 先清空表数据
        this.baseMapper.delete(null);

        // 按行业类型分别插入数据
        this.baseMapper.pushXyClLicenseInfo();  // 巡游车
        this.baseMapper.pushWyClLicenseInfo();  // 网约车
        this.baseMapper.pushHyClLicenseInfo();  // 货运车
        this.baseMapper.pushKyClLicenseInfo();  // 客运车
        this.baseMapper.pushZlClLicenseInfo();  // 租赁车
        this.baseMapper.pushJpClLicenseInfo();  // 驾培车
        this.baseMapper.pushGjClLicenseInfo();  // 公交车
        this.baseMapper.pushWxClLicenseInfo();  // 维修企业
    }
}