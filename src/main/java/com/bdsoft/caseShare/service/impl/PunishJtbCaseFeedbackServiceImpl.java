package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.mapper.PunishJtbCaseFeedbackMapper;
import com.bdsoft.caseShare.service.PunishJtbCaseFeedbackService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author shiwei
 * @description 针对表【PUNISH_JTB_CASE_FEEDBACK的数据库操作Service实现
 * @createDate 2022-10-25 14:12:27
 */
@Service
@DS("slave_1")
public class PunishJtbCaseFeedbackServiceImpl extends ServiceImpl<PunishJtbCaseFeedbackMapper, PunishJtbCaseFeedback> implements PunishJtbCaseFeedbackService {

    @Override
    public List<PunishJtbCaseFeedback> getList(List<String> list) {
        List<PunishJtbCaseFeedback> res = new ArrayList<>();
        if (!CollectionUtil.isEmpty(list)) {
            QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
            queryWrapper.in("CASE_ID", list);
            res = baseMapper.selectList(queryWrapper);
        }
        return res;
    }

    @Override
    public List<String> getToAdd1(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.isNull("DC0001_QZJ_STATUS");
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getReToAdd1(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.eq("DC0001_QZJ_STATUS", 1);
        queryWrapper.eq("DC0001_JTB_STATUS", 2);
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getToAdd2(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.isNull("DC0002_QZJ_STATUS");
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getReToAdd2(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.eq("DC0002_QZJ_STATUS", 1);
        queryWrapper.eq("DC0002_JTB_STATUS", 2);
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getToAdd3(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.isNull("DC0003_QZJ_STATUS");
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getReToAdd3(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.eq("DC0003_QZJ_STATUS", 1);
        queryWrapper.eq("DC0003_JTB_STATUS", 2);
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getToAdd4(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.isNull("DC0004_QZJ_STATUS");
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getReToAdd4(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.eq("DC0004_QZJ_STATUS", 1);
        queryWrapper.eq("DC0004_JTB_STATUS", 2);
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }

    @Override
    public List<String> getToAdd5(int limitNum) {
        List<String> resList = new ArrayList<>();
        QueryWrapper<PunishJtbCaseFeedback> queryWrapper = new QueryWrapper<>();
        queryWrapper.ne("CASE_TYPE_CODE", "SIMPLE_FLOW");
        queryWrapper.isNull("DC0005_QZJ_STATUS");
        queryWrapper.orderByDesc("FRONT_UPDATE_TIME");
        queryWrapper.last("LIMIT " + limitNum);
        List<PunishJtbCaseFeedback> list = baseMapper.selectList(queryWrapper);
        if (!CollectionUtil.isEmpty(list)) {
            resList = list.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
        }
        return resList;
    }
}




