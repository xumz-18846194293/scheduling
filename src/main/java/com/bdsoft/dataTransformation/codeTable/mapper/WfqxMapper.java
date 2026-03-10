package com.bdsoft.dataTransformation.codeTable.mapper;

import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@Mapper
public interface WfqxMapper extends BaseMapper<Wfqx> {

    void deleteTleisYwsjCfyjxmData();
}
