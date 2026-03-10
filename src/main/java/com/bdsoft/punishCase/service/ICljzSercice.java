package com.bdsoft.punishCase.service;

import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.bdsoft.punishCase.entity.CaseExtract;

import java.util.List;
import java.util.Map;

public interface ICljzSercice {

    List<CaseArchiveDirectory> getCaseArchiveDirectory(String Date);

    List<CaseExtract> getCaseExtract();

    List<CaseArchiveDirectory> list();

    List<CaseArchiveDirectory> getCaseArchiveDirectoryByCaseIds(List<String> caseIds);
}
