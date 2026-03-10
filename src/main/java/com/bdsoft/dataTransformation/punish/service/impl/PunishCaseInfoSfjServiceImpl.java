package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoMapper;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoSfjMapper;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoService;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoSfjService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.dataTransformation.punish.service.impl
 * @Author: lyc
 * @CreateTime: 2023-04-10  17:57
 * @Description: TODO
 * @Version: 1.0
 */

@Service
@DS("slave_1")
public class PunishCaseInfoSfjServiceImpl extends ServiceImpl<PunishCaseInfoSfjMapper, PunishCaseInfoSfj> implements IPunishCaseInfoSfjService {
    @Autowired
    private SfjService sfjService;
    @Autowired
    private IPunishCaseInfoSfjService iPunishCaseInfoSfjService ;
    //入库司法局处罚立案信息
    @Override
    public void setSfjCfxx() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入司法局处罚案件立案信息");
        log.setInterfaceNameUrl("/punishCaseInfo/setPunishCaseInfoData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            List<PunishCaseInfoSfj> punishCaseInfoList= sfjService.getsfjCfxx();
            List<PunishCaseParty> sfjDsrxx = sfjService.getSfjDsrxx();
            for (PunishCaseInfoSfj punishCaseInfoSfj:punishCaseInfoList) {
                for (PunishCaseParty punishCaseParty:sfjDsrxx) {
                    if (punishCaseInfoSfj.getCaseNum().equals(punishCaseParty.getCaseNum())){
                        if (!StrUtil.isBlankIfStr(punishCaseParty.getDSRMC())){
                            punishCaseInfoSfj.setParty_type_code("GR");
                        }else if (!StrUtil.isBlankIfStr(punishCaseParty.getDWMC())){
                            punishCaseInfoSfj.setParty_type_code("QY");
                        }
                    }
                }
            }
            //保存或更新到数据库
            Boolean result = true;

            if (result) {
                result = iPunishCaseInfoSfjService.saveOrUpdateBatch(punishCaseInfoList);
                Console.log("——导入立案信息——已导入数据" + punishCaseInfoList.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }

            if (result) {
                Console.log("——导入立案信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                System.out.println("接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setDataCount(punishCaseInfoList.size());
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }        }catch (Exception e){
            e.printStackTrace();
        }
    }
}