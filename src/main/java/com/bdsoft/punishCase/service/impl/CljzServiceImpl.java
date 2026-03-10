package com.bdsoft.punishCase.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.bdsoft.punishCase.entity.CaseExtract;
import com.bdsoft.punishCase.mapper.CljzMapper;
import com.bdsoft.punishCase.service.ICljzSercice;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.punishCase.service.impl
 * @Author: lyc
 * @CreateTime: 2023-09-08  10:51
 * @Description: 一包数据库数据源service
 * @Version: 1.0
 */

@Service
@DS("slave_9")
public class CljzServiceImpl implements ICljzSercice {

    @Resource
    private CljzMapper cljzMapper;

    @Override
    public List<CaseArchiveDirectory> getCaseArchiveDirectory(String Date) {
        return cljzMapper.getCaseArchiveDirectory(Date);
    }

    @Override
    public List<CaseExtract> getCaseExtract() {
        return cljzMapper.getCaseExtract();
    }

    @Override
    public List<CaseArchiveDirectory> list() {
        return cljzMapper.list();
    }

    @Override
    public List<CaseArchiveDirectory> getCaseArchiveDirectoryByCaseIds(List<String> caseIds) {
        if (CollectionUtils.isEmpty(caseIds)) {
            return Collections.emptyList();
        }
        return cljzMapper.getCaseArchiveDirectoryByCaseIds(caseIds);
    }
}