package com.bdsoft.dataTransformation.codeTable.mapper;

import com.bdsoft.dataTransformation.codeTable.entity.WfxwWfqx;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
public interface WfxwWfqxMapper extends BaseMapper<WfxwWfqx> {

    void delWfxwWfqxData();

    List<Map> getWfxwWfqx();
}
