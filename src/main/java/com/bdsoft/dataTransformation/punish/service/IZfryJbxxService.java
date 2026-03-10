package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.ZfryJbxx;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法人员信息表 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
public interface IZfryJbxxService extends IService<ZfryJbxx> {

    List<Map> getZfryJbxxData();

    List<Map> getTest();

    Integer syncZfryDataToFxyp();

    Integer syncJgxxDataToFxyp();

    Integer syncZfryRoleData(String nodeId, String roleId);
}
