package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterpriseBase;
import com.bdsoft.dataToGxsjsj.mapper.ArchiveEnterpriseBaseMapper;
import com.bdsoft.dataToGxsjsj.service.ArchiveEnterpriseBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@DS("slave_4")
public class ArchiveEnterpriseBaseServiceImpl extends ServiceImpl<ArchiveEnterpriseBaseMapper, ArchiveEnterpriseBase> 
    implements ArchiveEnterpriseBaseService {

    @Override
    @Transactional
    public void pushComBaseInfo() {
        // 先清空表数据
        this.baseMapper.delete(null);
        
        // 按行业类型分别插入数据
        this.baseMapper.pushXyComBaseInfo();  // 巡游企业
        this.baseMapper.pushWyComBaseInfo();  // 网约企业
        this.baseMapper.pushHyComBaseInfo();  // 货运企业
        this.baseMapper.pushKyComBaseInfo();  // 客运企业
        this.baseMapper.pushZlComBaseInfo();  // 租赁企业
        this.baseMapper.pushJpComBaseInfo();  // 驾培企业
        this.baseMapper.pushWxComBaseInfo();  // 维修企业
        this.baseMapper.pushSyComBaseInfo();  // 水运企业
        this.baseMapper.pushGdComBaseInfo();  // 轨道企业
    }
}