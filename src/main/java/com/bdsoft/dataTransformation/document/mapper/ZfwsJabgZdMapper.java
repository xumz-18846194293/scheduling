package com.bdsoft.dataTransformation.document.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ZfwsJabgZdMapper  extends BaseMapper<ZfwsJabg> {
    void deleteZfwsJabgZdData();
}
