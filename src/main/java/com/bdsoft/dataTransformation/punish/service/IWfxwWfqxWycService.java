package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.WfxwWfqxWyc;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 违法行为违法情形表-网约车系统 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
public interface IWfxwWfqxWycService extends IService<WfxwWfqxWyc> {

    List<Map> getWfxwWfqxWyc();

}
