package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonPermit;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchivePersonPermitMapper extends BaseMapper<ArchivePersonPermit> {
    void pushXyPeoplePermitInfo();  // 巡游人员许可
    void pushWyPeoplePermitInfo();  // 网约人员许可
    void pushHyPeoplePermitInfo();  // 货运人员许可
    void pushKyPeoplePermitInfo();  // 客运人员许可
    void pushJpPeoplePermitInfo();  // 驾培人员许可
    void pushWxPeoplePermitInfo();  // 维修人员许可
}