package com.bdsoft.evaluationIndexShare.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.evaluationIndexShare.entity.TblGxKxzb;
import com.bdsoft.evaluationIndexShare.service.TblGxKxzbService;
import com.bdsoft.evaluationIndexShare.mapper.TblGxKxzbMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author drh
 * @description 针对表【TBL_GX_KXZB(共享四包考核指标表)】的数据库操作Service实现
 * @createDate 2022-11-28
 */
@Service
@DS("slave_2")
public class TblGxKxzbServiceImpl extends ServiceImpl<TblGxKxzbMapper, TblGxKxzb>
        implements TblGxKxzbService {

    @Override
    public void batchInsert(List<TblGxKxzb> list) {
        if (list != null && list.size() > 0) {
            baseMapper.batchInsert(list);
        }
    }

    @Override
    public void batchDeleteByNf(Integer year) {
        if (year != null) {
            baseMapper.batchDeleteByNf(year);
        }
    }

    @Override
    public void batchDeleteByYf(Integer year, Integer month) {
        baseMapper.batchDeleteByYf(year, month);
    }
}




