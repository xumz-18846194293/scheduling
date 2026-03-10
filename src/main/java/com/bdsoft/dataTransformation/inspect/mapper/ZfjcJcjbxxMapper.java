package com.bdsoft.dataTransformation.inspect.mapper;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Mapper
public interface ZfjcJcjbxxMapper extends BaseMapper<ZfjcJcjbxx> {
    //检查处罚案件信息
    List<Map> getJccfajData(String Date);

    List<Map> manualMaintenanceJccfajData(String staDate);

    String getLastUpdateTime();

    int contrastJcjbxx(String startDate, String endDate);

    void updatebyCaseId(@Param("isQaa") String isQaa,@Param("isShouldQaa") String isShouldQaa,@Param("checklistId") String checklistId);
}
