package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonBase;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchivePersonBaseMapper extends BaseMapper<ArchivePersonBase> {
    void pushXyPeopleBaseInfo();  // 巡游人员
    void pushWyPeopleBaseInfo();  // 网约人员
    void pushJpPeopleBaseInfo();  // 驾培人员
    void pushKyPeopleBaseInfo();  // 客运人员
    void pushHyPeopleBaseInfo();  // 货运人员
    void updateHyPeopleInfo();    // 更新货运人员信息
}