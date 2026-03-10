package com.bdsoft.hbTicketingData.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.hbTicketingData.entity.PwzhifaAdBillFlowV;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
public interface PwzhifaDmMapper extends BaseMapper {

    Long selectMaxNum(String id,String tableName);
}
