package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.*;
import com.bdsoft.caseShare.mapper.*;
import com.bdsoft.caseShare.model.sfj.OneCommonCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;
import com.bdsoft.caseShare.service.TblCaseCommonCxlaService;
import com.bdsoft.caseShare.service.TblCaseCommonService;
import com.bdsoft.caseShare.service.TblCasePushSfjLogService;
import com.bdsoft.caseShare.utils.CaseCommonCaseCheckUtil;
import com.bdsoft.caseShare.utils.Dateutil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @ClassName: TblCaseCommonServiceImpl
 * @Author
 * @Date 2022/11/2
 * @Version 1.0
 */

@Service
@DS("slave_2")
public class TblCaseCommonServiceImpl extends ServiceImpl<TblCaseCommonBasicMapper, TblCaseCommonBasic> implements TblCaseCommonService {
    @Autowired
    private TblCaseCommonBasicMapper commonBasicMapper;

    @Autowired
    private TblCaseCommonAssignMapper commonAssignMapper;

    @Autowired
    private TblCaseCommonComplainMapper commonComplainMapper;

    @Autowired
    private TblCaseCommonElseMapper commonElseMapper;

    @Autowired
    private TblCaseCommonInspectionMapper commonInspectionMapper;

    @Autowired
    private TblCaseCommonMediaExposureMapper commonMediaExposureMapper;

    @Autowired
    private TblCaseCommonParallelMapper commonParallelMapper;

    @Autowired
    private TblCaseCommonPowerMapper commonPowerMapper;

    @Autowired
    private TblCaseCommonReportMapper commonReportMapper;

    @Autowired
    private TblCaseCommonStaffMapper commonStaffMapper;

    @Autowired
    private TblCaseCommonSuperiorMapper commonSuperiorMapper;

    @Autowired
    private TblCaseCommonCxlaService tblCaseCommonCxlaService;

    @Autowired
    private TblCasePushSfjLogService tblCasePushSfjLogService;

    @Override
    public void insertOneCommonCase(OneCommonCase one) {
        if (one != null && one.getBasic() != null) {
            //查询 caseCode
            QueryWrapper<TblCaseCommonBasic> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_code",one.getBasic().getCaseCode());
            commonBasicMapper.delete(queryWrapper);
            commonBasicMapper.insert(one.getBasic());
        }
        if (one != null && one.getAssign() != null) {
            QueryWrapper<TblCaseCommonAssign> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getAssign().getCaseId());
            commonAssignMapper.delete(queryWrapper);
            commonAssignMapper.insert(one.getAssign());
        }
        if (one != null && one.getComplain() != null) {
            QueryWrapper<TblCaseCommonComplain> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getComplain().getCaseId());
            commonComplainMapper.delete(queryWrapper);
            commonComplainMapper.insert(one.getComplain());
        }
        if (one != null && one.getElseOne() != null) {
            QueryWrapper<TblCaseCommonElse> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getElseOne().getCaseId());
            commonElseMapper.delete(queryWrapper);
            commonElseMapper.insert(one.getElseOne());
        }
        if (one != null && one.getInspection() != null) {
            QueryWrapper<TblCaseCommonInspection> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getInspection().getCaseId());
            commonInspectionMapper.delete(queryWrapper);
            commonInspectionMapper.insert(one.getInspection());
        }
        if (one != null && one.getMediaExposure() != null) {
            QueryWrapper<TblCaseCommonMediaExposure> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getMediaExposure().getCaseId());
            commonMediaExposureMapper.delete(queryWrapper);
            commonMediaExposureMapper.insert(one.getMediaExposure());
        }
        if (one != null && one.getParallel() != null) {
            QueryWrapper<TblCaseCommonParallel> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getParallel().getCaseId());
            commonParallelMapper.delete(queryWrapper);
            commonParallelMapper.insert(one.getParallel());
        }
        if (one != null && one.getPower() != null) {
            QueryWrapper<TblCaseCommonPower> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getPower().getCaseId());
            commonPowerMapper.delete(queryWrapper);
            commonPowerMapper.insert(one.getPower());
        }
        if (one != null && one.getReport() != null) {
            QueryWrapper<TblCaseCommonReport> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getReport().getCaseId());
            commonReportMapper.delete(queryWrapper);
            commonReportMapper.insert(one.getReport());
        }
        if (one != null && one.getStaff() != null && one.getStaff().size() > 0) {
            QueryWrapper<TblCaseCommonStaff> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getStaff().get(0).getCaseId());
            commonStaffMapper.delete(queryWrapper);
            commonStaffMapper.batchInsertCommonStaff(one.getStaff());
        }
        if (one != null && one.getSuperior() != null) {
            QueryWrapper<TblCaseCommonSuperior> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_id",one.getSuperior().getCaseId());
            commonSuperiorMapper.delete(queryWrapper);
            commonSuperiorMapper.insert(one.getSuperior());
        }
    }

    /**
     * 对案件进行推送过滤、校验及案件信息组装
     *
     * @param list 处罚决定日期和案件类型限制了的的可以insert的案件信息
     * @return List<OneCommonCase>
     */
    public List<OneCommonCase> transformAndFilter(List<PunishCaseCommonInfo> list) {
        List<OneCommonCase> resList = new ArrayList<>();
        if (list != null && list.size() > 0) {
            OneCommonCase newOne;
            for (PunishCaseCommonInfo one : list) {
                // 对案件进行过滤，案件状态不符合要求的不推送
//                if (filterCase(one)) {
                newOne = new OneCommonCase();
                // 组装成OneCommonCase
                newOne = transformCommon(one);
                resList.add(newOne);
//                }
            }
        }
        return resList;
    }

    /**
     * 对案件进行组装
     *
     * @param one 处罚决定日期和案件类型限制了的的可以insert的案件信息
     * @return OneCommonCase
     */
    public OneCommonCase transformCommon(PunishCaseCommonInfo one) {
        // 公共字段更新
        Integer infoSource = 0;
        if ("OLD_CF".equals(one.getSysCode())) {
            infoSource = 1;
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
            infoSource = 2;
        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
            infoSource = 3;
        }
        // basic表的ID
        String idBasic = null;
        // basic表的caseCode
        String caseCode = null;
        // basic表的caseId
        String caseId = null;
        if ("OLD_CF".equals(one.getSysCode())) {
            // 老处罚使用caseNum关联主表和附属表
            caseCode = one.getCaseNum();
            caseId = one.getCaseNum();
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode()) || "ZFXTBAXT".equals(one.getSysCode())) {
            // 其他网约车和新系统使用bdbh关联主表和附属表
            idBasic = one.getCaseNum();
            caseCode = one.getBdbh();
            caseId = one.getBdbh();
        }
        OneCommonCase res = new OneCommonCase();
        TblCaseCommonBasic basic = new TblCaseCommonBasic(idBasic, caseCode, infoSource);
        TblCaseCommonPower power = new TblCaseCommonPower(caseId, infoSource,basic.getId());
        List<TblCaseCommonStaff> staff = new ArrayList<>();
        TblCaseCommonStaff staff1 = new TblCaseCommonStaff(caseId, infoSource,basic.getId());
        TblCaseCommonStaff staff2 = new TblCaseCommonStaff(caseId, infoSource,basic.getId());
        TblCaseCommonInspection inspection = new TblCaseCommonInspection(caseId, infoSource,basic.getId());
        TblCaseCommonComplain complain = new TblCaseCommonComplain(caseId, infoSource,basic.getId());
        TblCaseCommonReport report = new TblCaseCommonReport(caseId, infoSource,basic.getId());
        TblCaseCommonElse elseOne = new TblCaseCommonElse(caseId, infoSource,basic.getId());
        TblCaseCommonAssign assign = new TblCaseCommonAssign(caseId, infoSource,basic.getId());
        TblCaseCommonMediaExposure mediaExposure = new TblCaseCommonMediaExposure(caseId, infoSource,basic.getId());
        TblCaseCommonParallel parallel = new TblCaseCommonParallel(caseId, infoSource,basic.getId());
        TblCaseCommonSuperior superior = new TblCaseCommonSuperior(caseId, infoSource,basic.getId());


        //power.setPowerId(one.getPowersNum());
        if("未取得《网络预约出租汽车运输证》，变相从事网约车经营活动".equals(one.getIllegalActivities())){
            power.setPowerCode("C1966600");
        }else if("未取得《网络预约出租汽车驾驶员证》，擅自从事网约车经营活动".equals(one.getIllegalActivities())){
            power.setPowerCode(" C1966800");
        }else if("未取得《网络预约出租汽车运输证》，擅自从事网约车经营活动".equals(one.getIllegalActivities())){
            power.setPowerCode(one.getPowersNum());
        }else{
            power.setPowerCode(one.getPowersNum());
        }
        power.setPowerName(one.getIllegalActivities());

//        staff1.setIdentityId(one.getEnforcePeople1Sfz());
        staff1.setIdentityId(one.getEnforcePeople1Id());
        staff1.setCardCode(one.getEnforcePeople1Code());
        staff1.setOfficeName(one.getEnforcePeople1Name());
        staff1.setSubjectId(null);

//        staff2.setIdentityId(one.getEnforcePeople2Sfz());
        staff2.setIdentityId(one.getEnforcePeople2Id());
        staff2.setCardCode(one.getEnforcePeople2Code());
        staff2.setOfficeName(one.getEnforcePeople2Name());
        staff2.setSubjectId(null);

        basic.setSubjectId("");
        basic.setDepartmentId("");
        basic.setRegistrant(one.getEnforcePeople1Name());

        Long legacount =  commonBasicMapper.countLegalReview(one.getCaseNum());
        if(legacount>0){
            basic.setIsLegalReview("1");
        }else{
            basic.setIsLegalReview("0");
        }
        //新增字段是否法制审核（1是，0否）
//        basic.setIsLegalReview(one.getIsLegalReview());

        //设置默认的 部门ID 和部门名称 总队下的 都默认总队
        if(!"733".equals(one.getOrganId()) &&//怀柔区交通局
                !"738".equals(one.getOrganId()) &&//房山区交通局
                !"740".equals(one.getOrganId()) &&//顺义区交通局
                !"741".equals(one.getOrganId()) &&//昌平区交通局
                !"742".equals(one.getOrganId()) &&//大兴区交通局
                !"737".equals(one.getOrganId()) &&//门头沟区交通局
                !"736".equals(one.getOrganId())){//延庆区交通局
            //装载数据来源部门id
            basic.setOrganId("119");
            //数据来源部门名称
            basic.setOrganName("北京市交通运输综合执法总队");
        }else{
            //装载数据来源部门id
            basic.setOrganId(one.getOrganId());
            //数据来源部门名称
            basic.setOrganName(one.getOrganName());
        }

        /** 一般案件结案信息 **/
        StringBuffer nameSb = new StringBuffer();
        nameSb.append("关于对当事人");
        if ("GR".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        } else if ("QY".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDwmc());
        } else if ("NON_COR_ORG".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        } else if ("INDIV_BUSI".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        }
        nameSb.append(one.getClph() + "号车违反" + one.getWfsyflfg() + one.getIllegalActivities() + "问题");
        basic.setName(nameSb.toString());
        basic.setEnforcementDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMD_PATTERN));
        basic.setRegistrantDate(Dateutil.strToDate(one.getCjsj(), Dateutil.YMD_PATTERN));
        basic.setFilingNumber(one.getBdbh());
        basic.setFilingDate(Dateutil.strToDate(one.getRegisterTime(), Dateutil.YMD_PATTERN));
        // GR、QY、NON_COR_ORG、INDIV_BUSI
        if ("GR".equals(one.getPartyTypeCode())) {
            basic.setPartyType(1);
            basic.setCitizenName(one.getDsrmc());
            basic.setContactPhoneCitizen(one.getDsrlxdh());
            basic.setCitizenCardType(one.getDsrsfzjlx());
            basic.setCitizenCardCode(one.getDsrzjhm());
            basic.setCitizenSex(CaseCommonCaseCheckUtil.transformCitizenSex(one.getDsrsfzjlx(), one.getDsrzjhm()));
            basic.setCitizenAddress(one.getZs());
            basic.setCitizenCompany(one.getDwmc());
        } else if ("QY".equals(one.getPartyTypeCode())) {
            basic.setPartyType(2);
            basic.setPrincipal(one.getFddbr());
            basic.setContactPhoneLegalperson(one.getDsrlxdh());
            basic.setCompanyName(one.getDwmc());
            basic.setOrganizationCode(one.getTyshxydm());
            basic.setOrganizationCodeType("01");
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setPrincipalType("9900");
            } else {
                basic.setPrincipalType(one.getZcxsbm());
            }
            basic.setAddress(one.getDwdz());
        } else if ("NON_COR_ORG".equals(one.getPartyTypeCode())) {
            basic.setPartyType(3);
            basic.setOtherOrganName(one.getDsrmc());
            basic.setOtherOrganPhoneNum(one.getDsrlxdh());
            basic.setOtherOrganCompanyName(one.getDwmc());
            basic.setOtherOrganCode(one.getTyshxydm());
            basic.setOtherOrganAddress(one.getDwdz());
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setOtherOrganType("9900");
            } else {
                basic.setOtherOrganType(one.getZcxsbm());
            }
        } else if ("INDIV_BUSI".equals(one.getPartyTypeCode())) {
            basic.setPartyType(4);
            basic.setSelfemployedCharteredCode(one.getTyshxydm());
            basic.setSelfemployedAddress(one.getDwdz());
            basic.setSelfemployedName(one.getDsrmc());
            basic.setSelfemployedType(one.getJyfsbm());
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setSelfemployedCompoase("9900");
            } else {
                basic.setSelfemployedCompoase(one.getZcxsbm());
            }
            basic.setSelfemployedManager(one.getDsrmc());
            basic.setSelfemployedContactWay(one.getDsrlxdh());
        } else {
            basic.setPartyType(9);
            basic.setOtherContent(null);
        }
        String cbr = "";
        if (!StrUtil.isEmptyIfStr(one.getCbr1()) && !"null".equals(one.getCbr1())) {
            cbr = one.getCbr1();
        }
        if (!StrUtil.isEmptyIfStr(one.getCbr2()) && !"null".equals(one.getCbr2())) {
            if (StrUtil.isEmptyIfStr(cbr)) {
                cbr = one.getCbr2();
            } else {
                cbr = cbr + "、" + one.getCbr1();
            }
        }
        basic.setUndertakerName(cbr);
        basic.setUndertakerOpinion(one.getCbryj());
        basic.setUndertakerDate(Dateutil.strToDate(one.getCbrspsj(), Dateutil.YMDHMS_PATTERN));
        basic.setResponsibleName(one.getZdfzr());
        basic.setResponsibleOpinion(one.getZdfzryj());
        basic.setResponsibleDate(Dateutil.strToDate(one.getZdfzrspsj(), Dateutil.YMDHMS_PATTERN));
        basic.setFilingRemarks(one.getLaspbz());
        basic.setCaseBaseContent(one.getLaspwfss());
        basic.setUndertakerId(null);
        /** 一般案件结案信息 **/


        /** 一般案件处罚决定执行 **/
        basic.setIllegalFacts(null);
        basic.setPunishmentCode(one.getBdbh());
        basic.setPunishmentDate(Dateutil.strToDate(one.getPunishDecisionTime(), Dateutil.YMDHM_PATTERN));
        if ("OLD_CF".equals(one.getSysCode()) || "WLYYCZQCJGFWXT".equals(one.getSysCode())) {
            basic.setPdSentDate(Dateutil.strToDate(one.getPunishDecisionWordTime(), Dateutil.YMDHM_PATTERN));
            basic.setPpSentDate(Dateutil.strToDate(one.getTzrq(), Dateutil.YMDHM_PATTERN));
        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
            String sdsj1 = one.getSdsj1();
            if (!StrUtil.isEmptyIfStr(sdsj1) && sdsj1.contains(",")) {
                String[] arr1 = sdsj1.split(",");
                List<String> list1 = Arrays.asList(arr1);
                sdsj1 = Collections.max(list1);
                one.setSdsj1(sdsj1);
            }
            String sdsj2 = one.getSdsj2();
            if (!StrUtil.isEmptyIfStr(sdsj2) && sdsj2.contains(",")) {
                String[] arr2 = sdsj2.split(",");
                List<String> list2 = Arrays.asList(arr2);
                sdsj2 = Collections.max(list2);
                one.setSdsj2(sdsj2);
            }
            basic.setPdSentDate(Dateutil.strToDate(one.getSdsj1(), Dateutil.YMDHM_PATTERN));
            basic.setPpSentDate(Dateutil.strToDate(one.getSdsj2(), Dateutil.YMDHM_PATTERN));
        }
        basic.setSentWay("01");
        if (!StrUtil.isEmptyIfStr(one.getPunishWay()) && one.getPunishWay().contains("警告")) {
            basic.setIsWarn(1);
        } else {
            basic.setIsWarn(0);
        }
        //校验是否罚款 IsFine 罚款金额FineSum
        if (!StrUtil.isEmptyIfStr(one.getPunishWay()) && one.getPunishWay().contains("罚款")){
//        !StrUtil.isEmptyIfStr(one.getFineSum()) && NumberUtil.isNumber(one.getFineSum())) {
            if(one.getConfiscateMoney()!=null && one.getConfiscateMoney().compareTo(new BigDecimal(0))== 1){
                basic.setFineSum(new BigDecimal(one.getFineSum()));
                basic.setIsFine(1);
            }else {
                basic.setFineSum(new BigDecimal(0));
                basic.setIsFine(0);
            }
        } else {
            basic.setIsFine(0);
        }

        if (!StrUtil.isEmptyIfStr(one.getPunishWay())) {
            if (one.getPunishWay().contains("暂扣许可证件")) {
                basic.setIsTdLicense(1);
                basic.setDetainPermitDays(one.getDetainPermitDays());
                basic.setStartdateWithhold(one.getStartdateWithhold());
                basic.setEnddateWithhold(one.getEnddateWithhold());
            } else {
                basic.setIsTdLicense(0);
            }
            if (one.getPunishWay().contains("没收违法所得")) {
                if(one.getConfiscateMoney()!=null && one.getConfiscateMoney().compareTo(new BigDecimal(0))== 1){
                    basic.setIsConfiscate(1);
                    basic.setConfiscateMoney(one.getConfiscateMoney());
                }else{
                    basic.setIsConfiscate(0);
                }
            } else {
                basic.setIsConfiscate(0);
            }
            if (one.getPunishWay().contains("没收非法财物")) {
                basic.setIsConfisProperty(1);
                basic.setConfiscateProMon(String.valueOf(one.getConfiscateProMon()));
            } else {
                basic.setIsConfisProperty(0);
            }
            if (one.getPunishWay().contains("行政拘留")) {
                basic.setIsDtain(1);
                basic.setDtainDays(one.getDtainDays());
                basic.setStartdateDetain(one.getStartdateDetain());
                basic.setEnddateDetain(one.getEnddateDetain());
            } else {
                basic.setIsDtain(0);
            }
            if (one.getPunishWay().contains("吊销许可证或营业执照")) {
                basic.setIsRevokeLicense(1);
            } else {
                basic.setIsRevokeLicense(0);
            }
            if (one.getPunishWay().contains("责令停产停业")) {
                basic.setIsOrderClosure(1);
                basic.setOrderClosureDetail(one.getOrderClosureDetail());
                basic.setStartdateOrderClosure(one.getStartdateOrderClosure());
                basic.setEnddateOrderClosure(one.getEnddateOrderClosure());
            } else {
                basic.setIsOrderClosure(0);
            }
            if (one.getPunishWay().contains("通报批评")) {
                basic.setIsReportCriticism("1");
            } else {
                basic.setIsReportCriticism("0");
            }
            if (one.getPunishWay().contains("降低资质等级")) {
                basic.setIsLowerGrade("1");
                basic.setLowerGradeHis(one.getLowerGradeHis());
                basic.setLowerGradeNew(one.getLowerGradeNew());
                basic.setLowerGradeDate(one.getLowerGradeDate());
            } else {
                basic.setIsLowerGrade("0");
            }
            if (one.getPunishWay().contains("限制开展生产经营活动")) {
                basic.setIsLimitProduce("1");
                basic.setStartdateLimitProduce(one.getStartdateLimitProduce());
                basic.setEnddateLimitProduce(one.getEnddateLimitProduce());
                basic.setLimitProduceDetail(one.getLimitProduceDetail());
            } else {
                basic.setIsLimitProduce("0");
            }
            if (one.getPunishWay().contains("责令关闭")) {
                basic.setIsOrderShut("1");
                basic.setOrderShutDate(one.getOrderShutDate());
            } else {
                basic.setIsOrderShut("0");
            }
            if (one.getPunishWay().contains("限制从业")) {
                basic.setIsLimitBusiness("1");
                basic.setStartdateLimitBusiness(one.getStartdateLimitBusiness());
                basic.setEnddateLimitBusiness(one.getEnddateLimitBusiness());
                basic.setLimitBusinessDetail(one.getLimitBusinessDetail());
            } else {
                basic.setIsLimitBusiness("0");
            }
            basic.setIsOther(0);
            if (!StrUtil.isEmptyIfStr(one.getPunishWay())) {
                if (one.getPunishWay().contains("其他")) {
                    basic.setIsOther(1);
                    basic.setOtherDetailContent(null);
                }
            }
//            closedState结案状态设置
//            01 正常结案、02 撤销立案
//            03 案件移送、04 不予处罚
//            05 撤销原处罚决定
//            06 终止      07 终结

//            if (one.getPunishWay().contains("撤销")) {
//                basic.setClosedState("02");
//            }else

            if (one.getPunishWay().contains("移送")) {
                basic.setClosedState("03");
            }else if (one.getPunishWay().contains("不予处罚")) {
                basic.setClosedState("04");
            }else if (one.getPunishWay().contains("撤销原处罚决定")) {
                basic.setClosedState("05");
            }else if (one.getPunishWay().contains("终止")) {
                basic.setClosedState("06");
            }else if (one.getPunishWay().contains("终结")) {
                basic.setClosedState("07");
            }else{
                QueryWrapper queryWrapper = new QueryWrapper();
                queryWrapper.eq("case_docking_id",basic.getId());
                List<TblCaseCommonCxla> cxlaList = tblCaseCommonCxlaService.list(queryWrapper);
                if(cxlaList!=null && cxlaList.size()>0){
                    basic.setClosedState("02");
                }else{
                    basic.setClosedState("01");
                }
            }

        }
        basic.setIsForce(0);
        basic.setIsLimitFree(0);
        basic.setIsDistress(0);
        basic.setIsDtainProperty(0);
        basic.setIsFress(0);
        basic.setIsOrtherForce(0);
        basic.setIsPlot(null);
        /** 一般案件处罚决定执行 **/


        /** 一般案件处罚信息 **/
        basic.setIsPartyExecution(1);
        basic.setPartyActivePerforDate(Dateutil.strToDate(one.getPunishDecisionTime(), Dateutil.YMD_PATTERN));
        basic.setIsOrganEnforce(0);
        basic.setOrganEnforcementDate(null);
        basic.setIsPeoplecourtActualExec(0);
        basic.setCourtActualExeDate(null);
        basic.setPostponedToDelay(null);
        basic.setApplyDateDelay(null);
        basic.setApprovalDateDelay(null);
        basic.setDeadlineStage(null);
        basic.setApplyDateStage(null);
        basic.setApprovalDateStage(null);
        basic.setStagesExection(null);
        basic.setDelayedExection(null);
        /** 一般案件处罚信息 **/

        /** 一般案件结案信息 **/
        basic.setClosedDate(Dateutil.strToDate(one.getCaseCloseTime(), Dateutil.YMDHM_PATTERN));

        /**
         *总队案件状态		司法局案件状态
         *  录入登记	LRDJ	01	立案
         *  未登记	WDJ
         *  检查阶段	JCJD
         *  立案审批	LASP
         *  调查取证	DCQZ	02	调查取证
         *  审查决定	SCJD	03	作出处罚决定
         *  送达执行	SDZX	04	处罚决定执行
         *  办结	BJ	        05	结案
         *  归档	GD
         *  结案报告	JA
         *  结案报告	JABG
         */
        if(StrUtil.isNotEmpty(one.getAjztbm())){
            if("BJ".equals(one.getAjztbm()) || "GD".equals(one.getAjztbm()) ||
                    "JA".equals(one.getAjztbm())||"JABG".equals(one.getAjztbm())){
                basic.setCurrentState("05");
            }else if("LRDJ".equals(one.getAjztbm()) || "WDJ".equals(one.getAjztbm()) ||
                    "JCJD".equals(one.getAjztbm())||"LASP".equals(one.getAjztbm())){
                basic.setCurrentState("01");
            }else if("DCQZ".equals(one.getAjztbm())){
                basic.setCurrentState("02");
            }else if("SCJD".equals(one.getAjztbm())){
                basic.setCurrentState("03");
            }else if("SDZX".equals(one.getAjztbm())){
                basic.setCurrentState("04");
            }else  {
                basic.setCurrentState("01");
            }
        }else{
            basic.setCurrentState("01");
        }


        basic.setClosedCaseInfo(null);
//        basic.setClosedState("01");
        /** 一般案件结案信息 **/

        /** 更新一般案件调查信息 **/
        if (!StrUtil.isEmptyIfStr(one.getZdfzrspsj())) {
            basic.setSurveyEndDate(Dateutil.strToDate(one.getZdfzrspsj(), Dateutil.YMDHM_PATTERN));
        } else {
            basic.setSurveyEndDate(Dateutil.strToDate(one.getCaseCloseTime(), Dateutil.YMDHM_PATTERN));
        }
        //修改告知书送达日期
        String informingbookDeliveryDate = one.getInformingbookDeliveryDate();
        if (!StrUtil.isEmptyIfStr(informingbookDeliveryDate)) {
            if(informingbookDeliveryDate.contains(",")){
                String[] arr3 = informingbookDeliveryDate.split(",");
                List<String> list3 = Arrays.asList(arr3);
                informingbookDeliveryDate = Collections.max(list3);
            }
            informingbookDeliveryDate = DateUtil.format(DateUtil.parse(informingbookDeliveryDate), "yyyy-MM-dd hh:mm");
            one.setInformingbookDeliveryDate(informingbookDeliveryDate);
        }
        basic.setInformingbookDeliveryDate(Dateutil.strToDate(one.getInformingbookDeliveryDate(), Dateutil.YMD_PATTERN));
        basic.setIsHearing(0);
        basic.setHearingDate(null);
        basic.setHearingHoldDate(null);
        basic.setIsOrderCorrect(0);
        basic.setCorrectType(null);
        basic.setCorrectStartdate(null);
        basic.setCorrectEnddate(null);
        if (one.getIsCollectiveDiscussion() != null && one.getIsCollectiveDiscussion() == 1) {
            basic.setIsCollectiveDiscussion(1);
        } else {
            basic.setIsCollectiveDiscussion(0);
        }
        basic.setIllegalEvidenceType("08");
        basic.setIllegalDescript(null);
        basic.setCollectiveDiscussionResult(null);
        basic.setLegalExaminaResult(null);
        basic.setCollectiveDiscussionDate(Dateutil.strToDate(one.getCollectiveDiscussionDate(), Dateutil.YMD_PATTERN));
        basic.setLegalExaminaDate(null);
        /** 更新一般案件调查信息 **/


        /** 一般案件结案信息 **/
        if (!StrUtil.isEmptyIfStr(one.getCaseSourceCode())) {
            /** 老处罚 **/
            /*
            ZCAJ	转出案件
            LDJB	政府交办
            TSAJ	投诉案件 -> 投诉
            JBAJ	举报案件 -> 举报
            FXCZF	非现场执法 -> 其他
            QT	    其他 -> 其他
            AJYS	案件移送
            JCAJ	检查案件 -> 现场检查
            QTLY	其他来源  -> 其他
            */
            if ("OLD_CF".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                if ("TSAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(2);
                }
                if ("JBAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(3);
                }
                if ("FXCZF".equals(one.getCaseSourceCode()) || "QT".equals(one.getCaseSourceCode()) || "QTLY".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
            }
            /** 网约车 **/
            /*
            JBAJ	举报案件 -> 举报
            WSJC	网上稽查   -> 其他
            TSAJ	投诉案件 -> 投诉
            JCAJ	检查案件 -> 现场检查
            AJYS	案件移送   -> 其他机关移送（平行移送）
            */
            if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                if ("TSAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(2);
                }
                if ("JBAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(3);
                }
                if ("AJYS".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(5);
                }
                if ("WSJC".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
            }
            /** 轨道 **/
            /*
            TSAJ	投诉案件 -> 投诉
            */
            if ("GDJTZFGLXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
            }
            /** 新系统 **/
            /*
            LDJB	上级交办 -> 上级交办
            QTLY	其他来源 ->其他
            AJYS	其他部门移送 -> 其他机关移送（平行移送）
            WNYJ	委内移交 -> 上级交办
            TSAJ	投诉举报
            TSAJ	投诉案件
            AJYS	案件移送 -> 其他机关移送（平行移送）
            JCAJ	检查案件 -> 现场检查
            WSJC	网上稽查 ->其他
            FXCZF	非现场检查 -> 其他
            */
            if ("ZFXTBAXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                // 先不推送   现在新系统录入投诉举报案件没有录入工单号 。可能是关联不上了 新系统没有  但是新系统做的投诉举报案件的原本的信件在ZFXW_TSDJ应该是有的  老处罚系统是不是也会传这个投诉数据呀
                // 一样的  做了案件的都是投诉举报  不会有表扬之类的 TODO
//                if ("TSAJ".equals(one.getCaseSourceCode())) {
//                    basic.setCaseSource(2);
//                    basic.setCaseSource(3);
//                }
                if ("AJYS".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(5);
                }
                if ("QTLY".equals(one.getCaseSourceCode()) || "WSJC".equals(one.getCaseSourceCode()) || "FXCZF".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
                if ("LDJB".equals(one.getCaseSourceCode()) || "WNYJ".equals(one.getCaseSourceCode()) || "SJJB".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(4);
                }
            }
            if(basic!=null && basic.getCaseSource()!=null){
                // 针对不同来源的案件，组装案件来源的对象数据
                switch (basic.getCaseSource()) {
                    case 1:
                        // 现场检查
                        inspection.setInspectionCode(one.getBdbh());
                        inspection.setInspectionObject(one.getDsrmc());
                        inspection.setInspectionItem(null);
                        inspection.setInspectionDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMD_PATTERN));
                        inspection.setInspectionAddress(one.getAddress());
                        if (StrUtil.isEmptyIfStr(one.getInspectionType())) {
                            inspection.setInspectionType("00");
                        } else {
                            inspection.setInspectionType(one.getInspectionType());
                        }
                        inspection.setInspectionMethod(one.getInspectionMethod());
                        inspection.setInspectionId(one.getInspectionId());
                        break;
                    case 2:
                        // 投诉
                        complain.setComplainSource(one.getComplainSource());
                        complain.setComplainPerson(one.getComplainPerson());
                        complain.setComplainPhone(one.getComplainPhone());
                        complain.setComplainItem(one.getComplainItem());
                        complain.setComplainWorkOrder(one.getComplaintNum());
                        complain.setComplainDate(Dateutil.strToDate(one.getComplainDate(), Dateutil.YMDHMS_PATTERN));
                        break;
                    case 3:
                        // 举报
                        report.setReportSource(one.getComplainSource());
                        report.setReportPerson(one.getComplainPerson());
                        report.setReportPhone(one.getComplainPhone());
                        report.setReportItem(one.getComplainItem());
                        report.setReportWorkOrder(one.getComplaintNum());
                        report.setReportDate(Dateutil.strToDate(one.getComplainDate(), Dateutil.YMDHMS_PATTERN));
                        break;
                    case 4:
                        // 上级交办 TODO 等推送
                        assign.setAssignItem(one.getAssignItem());
                        assign.setAssignName(one.getAssignName());
                        assign.setAssignDate(one.getAssignDate());
                        break;
                    case 5:
                        // 其他机关移送（平行移送）TODO 等推送
                        parallel.setOrganmoveItem(one.getOrganMoveItem());
                        parallel.setOrganmoveId("暂无数据");
                        parallel.setOrganmoveDate(one.getOrganMoveDate());
                        break;
                    case 6:
                        // 媒体曝光 TODO
                        break;
                    case 7:
                        // 其他
                        elseOne.setOtherItem(null);
                        break;
                    case 8:
                        // 其他机关移送（上级交办） TODO
                    default:
                        break;
                }
            }

        }
        basic.setApprovedPerson(null);
        basic.setApprovedDate(null);
        /** 一般案件结案信息 **/

        /** 一般案件不予处罚 **/
        // 不予处罚结案 TODO
        /** 一般案件不予处罚 **/


        basic.setIsInternet(one.getIsInternet());
        basic.setIsBureau(one.getIsBureau());
        basic.setIsInterentTrueFalse(one.getIsInterentTrueFalse());
        basic.setIsBureauTrueFalse(one.getIsBureauTrueFalse());
        basic.setIsMobile(one.getIsMobile());
        basic.setMobileNo(one.getMobileNo());
        basic.setLongitude(one.getLongitude());
        basic.setLatitude(one.getLatitude());
//        basic.setAdministration(one.getAdministration());
        basic.setAdministration(0);

        staff.add(staff1);
        staff.add(staff2);
        if ("GENERAL_FLOW".equals(one.getCaseTypeCode()) || "MAJOR_FLOW".equals(one.getCaseTypeCode())) {
            res.setBasic(basic);
            res.setPower(power);
            res.setStaff(staff);
            if(basic!=null && basic.getCaseSource()!=null){
                if (basic.getCaseSource() == 1) {
                    res.setInspection(inspection);
                }
                if (basic.getCaseSource() == 2) {
                    res.setComplain(complain);
                }
                if (basic.getCaseSource() == 3) {
                    res.setReport(report);
                }
                if (basic.getCaseSource() == 4) {
                    res.setAssign(assign);
                }
                if (basic.getCaseSource() == 5) {
                    res.setParallel(parallel);
                }

                if (basic.getCaseSource() == 7) {
                    res.setElseOne(elseOne);
                }
            }

        }
        return res;
    }

    @Override
    public void insertOneCommonCaseLog(OneCommonCase oneCommonCase, String erroMsg) {
        TblCasePushSfjLog tblCasePushSfjLog = new TblCasePushSfjLog();
        tblCasePushSfjLog.setCaseId(oneCommonCase.getBasic().getId());
        tblCasePushSfjLog.setUuid(IdUtil.simpleUUID());
        tblCasePushSfjLog.setErrorType(erroMsg);
        tblCasePushSfjLogService.save(tblCasePushSfjLog);


    }

    @Override
    public void updateHistoryData() {
        commonBasicMapper.updateHistoryData();
    }
}
