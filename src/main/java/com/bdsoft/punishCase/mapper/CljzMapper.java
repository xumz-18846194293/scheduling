package com.bdsoft.punishCase.mapper;

import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.bdsoft.punishCase.entity.CaseExtract;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface CljzMapper {

    List<CaseArchiveDirectory> getCaseArchiveDirectory(String Date) ;

    List<CaseExtract> getCaseExtract();

    List<CaseArchiveDirectory> list();

    List<CaseArchiveDirectory> getCaseArchiveDirectoryByCaseIds(List<String> caseIds);
}
