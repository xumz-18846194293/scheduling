package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterprisePermit;
import com.bdsoft.dataToGxsjsj.mapper.ArchiveEnterprisePermitMapper;
import com.bdsoft.dataToGxsjsj.service.ArchiveEnterprisePermitService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DS("slave_4")
public class ArchiveEnterprisePermitServiceImpl extends ServiceImpl<ArchiveEnterprisePermitMapper, ArchiveEnterprisePermit>
    implements ArchiveEnterprisePermitService {

    @Override
    @Transactional
    public void pushComLicenseInfo() {
        // 先清空表数据
        this.baseMapper.delete(null);
        
        // 按行业类型分别插入数据
        this.baseMapper.pushXyComLicenseInfo();  // 巡游企业
        this.baseMapper.pushWyComLicenseInfo();  // 网约企业
        this.baseMapper.pushHyComLicenseInfo();  // 货运企业
        this.baseMapper.pushKyComLicenseInfo();  // 客运企业
        this.baseMapper.pushZlComLicenseInfo();  // 租赁企业
        this.baseMapper.pushJpComLicenseInfo();  // 驾培企业
        this.baseMapper.pushWxComLicenseInfo();  // 维修企业
        this.baseMapper.pushSyComLicenseInfo();  // 水运企业
        this.baseMapper.pushGdComLicenseInfo();  // 轨道企业
    }
}