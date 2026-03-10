package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonInspection;
import com.bdsoft.caseShare.mapper.TblCaseCommonInspectionMapper;
import com.bdsoft.caseShare.service.TblCaseCommonInspectionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 现场检查即
 * @date 2025/3/7 22:19
 */
@Service
@DS("slave_2")
public class TblCaseCommonInspectionServiceImpl extends ServiceImpl<TblCaseCommonInspectionMapper, TblCaseCommonInspection> implements TblCaseCommonInspectionService {

    @Resource
    private TblCaseCommonInspectionMapper tblCaseCommonInspectionMapper;

    @Override
    public Map getxcjcByGxsjsj(String id) {
            List<Map> list = tblCaseCommonInspectionMapper.getxcjcByGxsjsj(id);
            if (list.size() > 0) {
                return list.get(0);
            }else{
                return null;
            }
    }
}
