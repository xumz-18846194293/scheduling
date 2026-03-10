package com.bdsoft.administrationMessage.service.impl;

import com.bdsoft.administrationMessage.entity.XzxkxygsxxLzxzxksj;
import com.bdsoft.administrationMessage.mapper.XzxkxygsxxLzxzxksjMapper;
import com.bdsoft.administrationMessage.service.IXzxkxygsxxLzxzxksjService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 行政许可信用公示信息、路政行政许可数据 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-07
 */
@Service
public class XzxkxygsxxLzxzxksjServiceImpl extends ServiceImpl<XzxkxygsxxLzxzxksjMapper, XzxkxygsxxLzxzxksj> implements IXzxkxygsxxLzxzxksjService {

    @Resource
    private XzxkxygsxxLzxzxksjMapper xzxkxygsxxLzxzxksjMapper;
    @Override
    public List<Map> test() {
        return xzxkxygsxxLzxzxksjMapper.test();
    }
}
