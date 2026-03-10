package com.bdsoft.dataTransformation.codeTable.mapper;

import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.codeTable.entity.Wfxw;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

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
@Mapper
public interface WfxwDrsjMapper extends BaseMapper<WfXWS> {

    void deleteWfxwData();

    List<Map> getWfxwWfqxWyc();


}
