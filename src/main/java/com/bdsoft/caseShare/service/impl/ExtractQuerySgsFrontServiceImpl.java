package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.mapper.TXyRecordsPunishSjtwMapper;
import com.bdsoft.caseShare.service.ExtractQuerySgsCaseService;
import com.bdsoft.caseShare.service.ExtractQuerySgsFrontService;
import com.bdsoft.caseShare.service.PunishSgsCaseFeedbackService;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author shiwei
 */
@Service
@DS("slave_4")
public class ExtractQuerySgsFrontServiceImpl extends ServiceImpl<TXyRecordsPunishSjtwMapper, TXyRecordsPunishSjtw>
        implements ExtractQuerySgsFrontService {

    @Autowired
    private TXyRecordsPunishSjtwMapper mapper;

    @Resource
    private ExtractQuerySgsCaseService extractQuerySgsCaseService;

    @Resource
    private PunishSgsCaseFeedbackService punishSgsCaseFeedbackService;

    @Override
    public List<PunishSgsCaseFeedback> getFrontList(String gxsjBegin, List<String> zdList, int allowDaysOfSgs) {
        List<ZfxwLaxx> frontList = mapper.getFrontList(gxsjBegin);
        List<PunishSgsCaseFeedback> resList = new ArrayList<>();
        PunishSgsCaseFeedback resOne = new PunishSgsCaseFeedback();
        if (!CollectionUtil.isEmpty(frontList)) {
            boolean underZd;
            boolean check = true;
            List<String> needPushDescList = new ArrayList<>();
            for (ZfxwLaxx one : frontList) {
                // 查询该案件在feedback表的记录，如果没有记录或者need_push为2，则需要更新
                PunishSgsCaseFeedback feedback = punishSgsCaseFeedbackService.getById(one.getAjid());
                if (feedback == null || feedback.getNeedPush() == null || feedback.getNeedPush() == 2) {
                    check = true;
                    needPushDescList = new ArrayList<>();
                    resOne = new PunishSgsCaseFeedback();
                    resOne.setCaseId(one.getAjid());
                    resOne.setFrontGxsj(one.getGxsj());
                    resOne.setNeedPush(1);
                    resOne.setCfWsh(one.getAjbh());
                    resOne.setCfJdrq(DateUtil.parse(one.getCfjdsj()));
                    // 前置机的sgsajsc为1
                    if (!"1".equals(one.getSgsajsc())) {
                        check = false;
                        needPushDescList.add("前置机zfxw_laxx表的字段sgsajsc=" + one.getSgsajsc() + "，不等于字符串1，不通过");
                    } else {
                        needPushDescList.add("前置机zfxw_laxx表的字段sgsajsc=" + one.getSgsajsc() + "，等于字符串1，通过");
                    }
                    // 处罚公示期限必须是大于0的值:排除空值 null字符串 0
                    if (!StrUtil.isEmptyIfStr(one.getSysCode()) && !"null".equals(one.getSysCode()) && Integer.valueOf(one.getSysCode()) > 0) {
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段cf_cfgsqx=" + one.getSysCode() + "，是大于0的数字，通过");
                    } else {
                        check = false;
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段cf_cfgsqx=" + one.getSysCode() + "，不是大于0的数字，不通过");
                    }
                    // 不是新系统案件
                    if (!"ZFXTBAXT".equals(one.getSysName())) {
                        check = false;
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段sys_code=" + one.getSysName() + "，不是新系统的案件，不通过");
                    } else {
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段sys_code=" + one.getSysName() + "，是新系统的案件，通过");
                    }
                    // 只保留总队下的机构，排除掉区交通局
                    underZd = false;
                    for (String nodeid : zdList) {
                        if (one.getZdid().equals(nodeid)) {
                            underZd = true;
                            break;
                        }
                    }
                    if (!underZd) {
                        check = false;
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段zdid=" + one.getZdid() + "，不是总队下的案件，不通过");
                    } else {
                        needPushDescList.add("前置机ZFXW_GX_SGSXX表的字段zdid=" + one.getZdid() + "，是总队下的案件，通过");
                    }
                    //临时解决双公示推送数据超限问题
                    if(!"e4032af6c211479d884e312d24dfa0e5".equals(one.getAjid())&&
                            !"aaf7ec8ac4154d66ab496b705e0b5ecf".equals(one.getAjid())&&
                            !"85f980b3d9b94c34a5057a5198475a15".equals(one.getAjid())&&
                            !"53a36315e7a74efda76cb70d4aa99e74".equals(one.getAjid())&&
                            !"78f554fab423472ab2975aaf158dd40e".equals(one.getAjid())&&
                            !"3e9eacb84fdc42c99735161db6dfaa9d".equals(one.getAjid())){

                        // 处罚决定时间，是正常的时间且没超过期限
                        Map<String, String> map = checkCfjdsj(one.getCfjdsj(), allowDaysOfSgs);
                        if (map != null && "no".equals(map.get("ok"))) {
                            check = false;
                            needPushDescList.add(map.get("msg"));
                        } else {
                            needPushDescList.add(map.get("msg"));
                        }
                    }

                    // 当事人员有数据
                    if (StrUtil.isBlankIfStr(one.getAjlx())) {
                        check = false;
                        needPushDescList.add("前置机ZFXW_DSRXX表的字段AJID=" + one.getAjlx() + "，为空，不通过");
                    } else {
                        needPushDescList.add("前置机ZFXW_DSRXX表的字段AJID=" + one.getAjlx() + "，不为空，通过");
                    }
                    // 处罚方式，不能是不予处罚
                    if (StrUtil.isNotBlank(one.getCffs()) && one.getCffs().contains("不予处罚")) {
                        check = false;
                        needPushDescList.add("前置机ZFXW_LAXX表的字段CFFS=" + one.getCffs() + "，包含不予处罚，不通过");
                    } else {
                        needPushDescList.add("前置机ZFXW_LAXX表的字段CFFS=" + one.getCffs() + "，不包含不予处罚，通过");
                    }
                    // 查询拦截表，不能被拦截
                    String allowPush = extractQuerySgsCaseService.selectPunishNotToSgsCase(one.getAjid());
                    if (StrUtil.isBlankIfStr(allowPush) || "1".equals(allowPush)) {
                        needPushDescList.add("分析研判punish_not_to_sgs_case表的字段allow_push=" + allowPush + "，该案件未被拦截，通过");
                    } else {
                        check = false;
                        needPushDescList.add("分析研判punish_not_to_sgs_case表的字段allow_push=" + allowPush + "，该案件被拦截，不通过");
                    }

                    // 查询前置机的给委里的表，没有推送过
                    String id = extractQuerySgsCaseService.selectGxzfzdSgsId(one.getAjid());
                    if (StrUtil.isNotBlank(id)) {
                        check = false;
                        needPushDescList.add("前置机GXZFZD.t_xy_records_punish_sjtw表的字段id=" + id + "，该案件已经推送过前置机，不通过");
                    } else {
                        needPushDescList.add("前置机GXZFZD.t_xy_records_punish_sjtw表的字段id=" + id + "，该案件没有推送过前置机，通过");
                    }

                    if (check) {
                        resOne.setNeedPush(1);
                        resOne.setNeedPushDesc("校验通过：" + needPushDescList.stream().collect(Collectors.joining("。")));
                    } else {
                        resOne.setNeedPush(2);
                        resOne.setNeedPushDesc("校验不通过：" + needPushDescList.stream().collect(Collectors.joining("。")));
                    }

                    resList.add(resOne);
                }
            }
        }
        return resList;
    }

    public static Map<String, String> checkCfjdsj(String cfjdsj, int allowDaysOfSgs){
        Map<String, String> map = new HashMap<>();
        String res = "";
        String okRes = "";
        if (StrUtil.isNotBlank(cfjdsj)) {
            if (cfjdsj.length() >= 10) {
                cfjdsj = cfjdsj.substring(0, 10);
                DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDateTime time = LocalDate.parse(cfjdsj, df).atStartOfDay();
                LocalDate now = LocalDate.now();
                String nowStr = now.format(df);
                int a = Math.toIntExact(ChronoUnit.DAYS.between(now, time.toLocalDate()));
                if (a <= allowDaysOfSgs) {
                    res = "前置机ZFXW_LAXX表的字段cfjdsj=" + cfjdsj + "，当前时间nowStr=" + nowStr + "，配置的最小间隔allowDaysOfSgs=" + allowDaysOfSgs + "，实际计算结果=" + a + "，小于等于配置，不通过";
                } else {
                    okRes = "前置机ZFXW_LAXX表的字段cfjdsj=" + cfjdsj + "，当前时间nowStr=" + nowStr + "，配置的最小间隔allowDaysOfSgs=" + allowDaysOfSgs + "，实际计算结果=" + a + "，大于配置，通过";
                }
            } else {
                res = "前置机ZFXW_LAXX表的字段cfjdsj=" + cfjdsj + "，长度小于10，不通过";
            }
        } else {
            res = "前置机ZFXW_LAXX表的字段cfjdsj=" + cfjdsj + "，处罚决定时间为空，不通过";
        }
        if (StrUtil.isNotBlank(res)) {
            map.put("ok", "no");
            map.put("msg", res);
        } else {
            map.put("ok", "yes");
            map.put("msg", okRes);
        }
        return map;
    }

    public static void main(String[] args) {
        Map<String, String> a = checkCfjdsj("2025-02-24 13:41:36", -10);
        System.out.println(a.get("ok"));
        System.out.println(a.get("msg"));
    }
}
