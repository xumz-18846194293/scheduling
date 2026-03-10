package com.bdsoft.bigScreenExtract.fzjd.service;

import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZDZBB(大屏-数据资源-年指标表)】的数据库操作Service
* @createDate 2022-05-31 19:35:55
*/
public interface DpFzjdNzdzbbService extends IService<DpFzjdNzdzbb> {

    void extractDpNzdzbbData();

    List<DpFzjdNzdzbb> getDpFzjdNzdzbbData();
}
