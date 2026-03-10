package com.bdsoft.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.system.entity.SysLog;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;


/**
 * <p>
 * 订单日志表 Mapper 接口
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
@Repository
public interface SysMapper extends BaseMapper<SysLog> {
    List<SysLog> getLogData(Map<String,Object> map);
}
