package com.bdsoft.dataTransformation.punish.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.STreeNode;
import com.bdsoft.dataTransformation.punish.mapper.STreenodeMapper;
import com.bdsoft.dataTransformation.punish.service.STreeNodeService;
import org.springframework.stereotype.Service;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName STreeNodeServiceImpl.java
 * @createTime 2024年01月15日 18:08:00
 */
@Service
@DS("slave_1")
public class STreeNodeServiceImpl extends ServiceImpl<STreenodeMapper, STreeNode> implements STreeNodeService {
}
