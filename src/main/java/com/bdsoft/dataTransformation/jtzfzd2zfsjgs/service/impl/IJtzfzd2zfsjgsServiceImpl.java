package com.bdsoft.dataTransformation.jtzfzd2zfsjgs.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.jtzfzd2zfsjgs.entity.Jtzfzd2zfsjgs;
import com.bdsoft.dataTransformation.jtzfzd2zfsjgs.mapper.Jtzfzd2zfsjgsMapper;
import com.bdsoft.dataTransformation.jtzfzd2zfsjgs.service.IJtzfzd2zfsjgsService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 描述.养护数据定时抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName IJtzfzd2zfsjgsServiceImpl.java
 * @createTime 2023年11月30日 18:36:00
 */
@Service
@DS("slave_2")
public class IJtzfzd2zfsjgsServiceImpl extends ServiceImpl<Jtzfzd2zfsjgsMapper, Jtzfzd2zfsjgs> implements IJtzfzd2zfsjgsService {

    @Resource
    private IPunishCaseInfoService punishCaseInfoService;

    @Resource
    private IPunishCasePartyService punishCasePartyService;

    @Override
    public void syncJtzfzd2zfsjgsData() {
        LambdaQueryWrapper<PunishCaseInfo> punishCaseInfoWrapper = new LambdaQueryWrapper<>();
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter dft = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        dateTime = dateTime.minusMinutes(60);
        //取60分钟前到现在的处罚案件
        punishCaseInfoWrapper.ge(PunishCaseInfo::getOperateDate, dateTime.format(dft));
        punishCaseInfoWrapper.ne(PunishCaseInfo::getSysCode, "OLD_CF");
        List<PunishCaseInfo> punishCaseInfoList = punishCaseInfoService.list(punishCaseInfoWrapper);
        List<String> caseNumList = punishCaseInfoList.stream().map(PunishCaseInfo::getCase_num).collect(Collectors.toList());
        // 先删除最近1小时内可能同步过的数据,然后再同步插入数据
        if(caseNumList.size() > 0) {
            LambdaQueryWrapper<Jtzfzd2zfsjgs> sjgsWrapper = new LambdaQueryWrapper<>();
            sjgsWrapper.in(Jtzfzd2zfsjgs::getBdbh, caseNumList);
            this.remove(sjgsWrapper);
            List<Jtzfzd2zfsjgs> zfsjgsList = new ArrayList<>();
            LambdaQueryWrapper<PunishCaseParty> partyWrapper = new LambdaQueryWrapper<>();
            partyWrapper.in(PunishCaseParty::getCaseNum, caseNumList);
            //当事人信息
            List<PunishCaseParty> partyList = punishCasePartyService.list(partyWrapper);
            Map<String, List<PunishCaseParty>> partyMap = partyList.stream().collect(Collectors.groupingBy(PunishCaseParty::getCaseNum));
            Jtzfzd2zfsjgs zfsjgs;
            List<PunishCaseParty> tempPartyList;
            for(PunishCaseInfo info : punishCaseInfoList) {
                zfsjgs = new Jtzfzd2zfsjgs();
                // 检查编号-案件编号
                zfsjgs.setJcbh(info.getCase_num());
                // 检查时间-检查开始时间
                zfsjgs.setJcsj(info.getCheck_start_time());
                // 录入时间-创建时间
                zfsjgs.setRbrq(info.getCjsj());
                // 执法大队名称-大队名称
                zfsjgs.setZfddmc(info.getEnforce_organ_name());
                tempPartyList = partyMap.get(info.getCase_num());
                if(tempPartyList != null && tempPartyList.size() > 0) {
                    // 当事人-当事人名称逗号拼接
                    zfsjgs.setDsr(String.join(",", tempPartyList.stream().map(PunishCaseParty::getDSRMC).collect(Collectors.toList())));
                    // 身份证号-当事人证件号码逗号拼接
                    zfsjgs.setSfzh(String.join(",", tempPartyList.stream().map(PunishCaseParty::getDSRZJHM).collect(Collectors.toList())));
                }
                // 违章行为-违章行为
                zfsjgs.setWzxw(info.getWzxw());
                // 单位名称-
                zfsjgs.setDwmc("");
                // 单位地址-
                zfsjgs.setDwdz("");
                // 法人代表-法人代表
                zfsjgs.setFrdb(info.getFrdb());
                zfsjgs.setCfdx("");
                zfsjgs.setZfry1("");
                zfsjgs.setZfry2("");
            }
        }

    }
}
