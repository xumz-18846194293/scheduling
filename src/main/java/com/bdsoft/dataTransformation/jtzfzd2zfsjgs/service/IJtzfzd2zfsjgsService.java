package com.bdsoft.dataTransformation.jtzfzd2zfsjgs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.jtzfzd2zfsjgs.entity.Jtzfzd2zfsjgs;


/**
 * 描述.养护数据定时抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName IJtzfzd2zfsjgsService.java
 * @createTime 2023年11月30日 18:36:00
 */
public interface IJtzfzd2zfsjgsService extends IService<Jtzfzd2zfsjgs> {
    void syncJtzfzd2zfsjgsData();
}
