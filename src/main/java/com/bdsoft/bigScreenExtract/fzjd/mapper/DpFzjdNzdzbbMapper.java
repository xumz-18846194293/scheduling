package com.bdsoft.bigScreenExtract.fzjd.mapper;

import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZDZBB(大屏-数据资源-年指标表)】的数据库操作Mapper
* @createDate 2022-05-31 19:35:55
* @Entity com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb
*/
public interface DpFzjdNzdzbbMapper extends BaseMapper<DpFzjdNzdzbb> {

    List<String> getZdIdList();

    List<DpFzjdNzdzbb> getDpNzdzbbData(int year);
}




