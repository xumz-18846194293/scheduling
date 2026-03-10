package com.bdsoft.dataToGxsjsj.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehBase;
import com.bdsoft.dataToGxsjsj.mapper.ArchiveVehBaseMapper;
import com.bdsoft.dataToGxsjsj.service.ArchiveVehBaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@DS("slave_4")
public class ArchiveVehBaseServiceImpl extends ServiceImpl<ArchiveVehBaseMapper, ArchiveVehBase> implements ArchiveVehBaseService {

    @Override
    @Transactional
    public void pushClBaseInfo() {
        // 删除表所有数据
        this.baseMapper.delete(null);
        // 插入巡游数据
        this.baseMapper.pushXyClBaseInfo();
        // 插入网约数据
        this.baseMapper.pushWyClBaseInfo();
        // 插入驾培数据
        this.baseMapper.pushJpClBaseInfo();
        // 插入租赁数据
        this.baseMapper.pushZlClBaseInfo();
        // 插入客运数据
        this.baseMapper.pushKyClBaseInfo();
        // 插入货运数据
        this.baseMapper.pushHyClBaseInfo();
    }
}