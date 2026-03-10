package com.bdsoft.bigScreenExtract.fzjd.service;

import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZBB(大屏-法治监督-年指标表)】的数据库操作Service
* @createDate 2022-05-31 09:07:06
*/
public interface DpFzjdNzbbService extends IService<DpFzjdNzbb> {

    List<DpFzjdNzbb> getDpFzjdNzbbData();

    void extractDpNzbbData();
}
