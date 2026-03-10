package com.bdsoft.bigScreenExtract.fzjd.mapper;

import com.bdsoft.bigScreenExtract.fzjd.DO.Bmxxb;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZBB(大屏-法治监督-年指标表)】的数据库操作Mapper
* @createDate 2022-05-31 09:07:06
* @Entity com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb
*/
@Repository
public interface DpFzjdNzbbMapper extends BaseMapper<DpFzjdNzbb> {

    DpFzjdNzbb getDpFzjdNzbbData(Integer year);

    void qzjBmxxbHandler();
}




