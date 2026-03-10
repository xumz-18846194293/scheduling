package com.bdsoft.pushGxsjsjCaseToSfj.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.caseShare.entity.sfj.*;
import com.bdsoft.caseShare.service.*;
import com.bdsoft.caseShare.utils.CaseCommonCaseCheckUtil;
import com.bdsoft.laxxGpsZh.mapper.ZfxwLaxxMapper;
import com.bdsoft.pushGxsjsjCaseToSfj.service.PushGxsjsjCaseToSfjService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CoordinateTransform;
import com.bdsoft.util.ResultData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author bdsoft
 * @version 1.0
 * @description: TODO
 * @date 2025/3/6 9:23
 */
@Service
@Slf4j
@DS("slave_4")
public class PushGxsjsjCaseToSfjServiceImpl implements PushGxsjsjCaseToSfjService {

    @Resource
    private ZfxwLaxxMapper zfxwLaxxMapper;

    @Resource
    private TblCaseCommonService tblCaseCommonService;

    @Resource
    private TblCaseCommonOffSiteInspectionService tblCaseCommonOffSiteInspectionService;

    @Resource
    private TblCaseCommonElseService tblCaseCommonElseService;

    @Resource
    private TblCaseCommonStaffService tblCaseCommonStaffService;

    @Resource
    private TblCaseCommonPowerService tblCaseCommonPowerService;

    @Resource
    private TblCaseCommonInspectionService tblCaseCommonInspectionService;

    @Resource
    private TblCaseCommonComplainService tblCaseCommonComplainService;

    @Resource
    private TblCaseCommonAssignService tblCaseCommonAssignService;

    @Resource
    private TblCaseCommonMediaExposureService tblCaseCommonMediaExposureService;


    @Resource
    private TblCasePushSfjLogService tblCasePushSfjLogService;

    @Resource
    private ISysLogService iSysLogService;

    @Resource
    private TblCaseCommonStaffFzshService tblCaseCommonStaffFzshService;

    @Resource
    private TblCaseCommonParallelService tblCaseCommonParallelService;


    /**
     * @description: 推送GXSJSJ模式下1包数据直接到司法局前置机
     * @author 徐明志
     * @date 2025/3/6 9:43
     * @version 1.0
     */
    @Override
    public ResultData pushGxsjsjCaseToSfj(String jckssj) throws InterruptedException {
//        String erromsg = "";
        StringBuilder erromsg = new StringBuilder();
//        int count = 0;
        // 声明线程安全的计数器
        AtomicInteger count = new AtomicInteger(0);

        List<Map> datamap = zfxwLaxxMapper.selectGxsjsjCase(jckssj);
        log.info("=====tssfj===执行司法局--推送GXSJSJ模式==数据查询完成待推送数据量：" + datamap.size());
        //处理数据

        // 开启多线程
        // 创建线程池：固定5个线程
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                5, // corePoolSize
                5, // maxPoolSize
                60L, TimeUnit.SECONDS, // keepAliveTime
                new LinkedBlockingQueue<>(), // 阻塞队列
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );
        CountDownLatch latch = new CountDownLatch(5); //精确控制线程每个任务是否执行完成
        // 将 List<Map> 平均分为5组
        int threadCount = 5;
        int totalSize = datamap.size();
        int batchSize = (int) Math.ceil((double) totalSize / threadCount);
        System.out.println("=====tssfj===执行司法局--推送GXSJSJ模式==开始提交任务...");
        long startTime = System.currentTimeMillis();
        for (int threadIndex = 0; threadIndex < threadCount; threadIndex++) {
            int fromIndex = threadIndex * batchSize;
            int toIndex = Math.min((threadIndex + 1) * batchSize, totalSize);

            // 切分数据子列表
            List<Map> subList = datamap.subList(fromIndex, toIndex);
            final int taskId = threadIndex;
            // 提交线程任务
            executor.submit(() -> {
                for (Map map : subList) {
                    try {
                        processData(map);
                        int i = count.get();
                        if (i > 0) {
                            if (i % 100 == 0) {
                                log.info("=====tssfj===执行司法局--推送GXSJSJ模式==推送数据百分比：" + ((double) datamap.size() / i) * 100 + "具体数量：" + count);
                            }
                        }
                        count.incrementAndGet();
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println("【=====tssfj===执行司法局--推送GXSJSJ模式==异常】CASE_CODE：" + map.get("CASE_CODE") + "：" + "异常信息" + e.getMessage());
                        erromsg.append("错误数据：CASE_CODE：" + map.get("CASE_CODE") + e.getMessage() + "\n");
                        log.error("=====tssfj===执行司法局--推送GXSJSJ模式==异常：" + e.getMessage());
                        log.error("=====tssfj===执行司法局--推送GXSJSJ模式==异常：" + e);
                        log.error("=====tssfj===执行司法局--推送GXSJSJ模式==异常：", e);
                        // 获取根本原因
                        Throwable rootCause = e;
                        while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
                            rootCause = rootCause.getCause();
                        }
                        // 构建更详细的错误信息
                        String errorDetails = "【=====tssfj===执行司法局--推送GXSJSJ模式==异常】" +
                                "CASE_CODE：" + (map.get("CASE_CODE") != null ? map.get("CASE_CODE") : "未知") +
                                "，异常类型：" + e.getClass().getName() +
                                "，异常信息：" + (e.getMessage() != null ? e.getMessage() : "无具体信息") +
                                "，根本原因：" + (rootCause.getMessage() != null ? rootCause.getMessage() : "无具体信息");

                        System.out.println(errorDetails);
                        // 使用正确的日志记录器记录完整的异常信息
                        log.error(errorDetails, e);
                    }finally {
                        // 无论任务成功还是失败，都必须减少计数器
                        latch.countDown();
                    }
                }
            });
        }
        // 关闭线程池并等待任务完成
        executor.shutdown();
//        executor.awaitTermination(5, TimeUnit.MINUTES);
        long elapsed = System.currentTimeMillis() - startTime;
        try {
            // 主线程等待所有任务完成
            if (latch.await(2, TimeUnit.HOURS)) {
                System.out.println("=====tssfj===执行司法局--推送GXSJSJ模式==所有任务已完成！用时"+elapsed/1000+"秒");
            } else {
                System.out.printf("=====tssfj===执行司法局--推送GXSJSJ模式== 超时！未完成任务数: %d%n", latch.getCount());
                // 尝试强制关闭线程池
                List<Runnable> unfinished = executor.shutdownNow();
                System.out.println("=====tssfj===执行司法局--推送GXSJSJ模式==强制关闭线程池，未执行任务数: " + unfinished.size());
            }
        } catch (InterruptedException e) {
            System.out.println("=====tssfj===执行司法局--推送GXSJSJ模式==等待被中断");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        tblCaseCommonService.updateHistoryData();
        log.info("=====tssfj=完成==执行司法局--推送GXSJSJ模式==数据推送完成，推送数据量：" + datamap.size());

        return new ResultData(count, "推送司法局前置机成功，此次推送案件量应退送" + datamap.size() + "条 实际推送：" + count + "\n" + erromsg);
    }

    /**
     * @description: 重新推送司法局报错数据
     * @author 徐明志
     * @date 2025/3/6 9:45
     * @version 1.0
     */
    @Override
    public ResultData pushGxsjsjErrorCaseToSfj(String jckssj, String erroMsg) {
        List<Map> datamap = zfxwLaxxMapper.selectGxsjsjCaseErro(jckssj, erroMsg);
        log.info("=====tssfj===执行司法局--推送GXSJSJ模式==“错误数据”数据查询完成待推送数据量：" + datamap.size());
        int count = 0;
        //处理数据
        for (Map map : datamap) {
            processData(map);
            count++;
        }
        log.info("=====tssfj=完成==执行司法局--推送GXSJSJ模式==“错误”数据推送完成，推送数据量：" + datamap.size());
        return new ResultData(count, "推送司法局前置机成功，此次推送案件量应退送" + datamap.size() + "条 实际推送：" + count);
    }

    private void processData(Map map) {
        TblCaseCommonBasic tblCaseCommonBasic = new TblCaseCommonBasic(String.valueOf(map.get("ID")), String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))));
//                        log.info("【正在处理的ID】：" + String.valueOf(map.get("ID")));
        if("京交【总】〔2025〕第0401-005437号".equals(String.valueOf(map.get("TSDH")))) {
            log.info("=====tssfj======TSDH：" + String.valueOf(map.get("TSDH")) + "=======");
        }
        int caseSource;
        if (StrUtil.isNotBlank(String.valueOf(map.get("CASE_SOURCE")))) {
            caseSource = Integer.valueOf(String.valueOf(map.get("CASE_SOURCE")));
            QueryWrapper query = new QueryWrapper();
            query.eq("CASE_DOCKING_ID", String.valueOf(map.get("ID")));
            //        0	非现场检查
            //        案件来源
            //        1	现场检查
            //        2	投诉
            //        3.举报
            //        4	上级交办
            //        5	其他机关移送（平行移送）
            //        6	媒体曝光
            //        7	其他
            if (caseSource == 0) {
                List<TblCaseCommonOffSiteInspection> fxcjcList = tblCaseCommonOffSiteInspectionService.list(query);
                TblCaseCommonOffSiteInspection fxcjc = new TblCaseCommonOffSiteInspection(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                if (fxcjcList.size() > 0) {
                    fxcjc = fxcjcList.get(0);
                }
                fxcjc.setInspectionCode(String.valueOf(map.get("CASE_CODE")));
                fxcjc.setInspectionObject(String.valueOf(map.get("NAME")));
                fxcjc.setInspectionAddress(StrUtil.cleanBlank(String.valueOf(map.get("INSPECTION_ADDRESS"))));
                fxcjc.setInspectionType("04");
                if(map.get("ENFORCEMENT_DATE")!=null){
                    fxcjc.setInspectionDate(DateUtil.parseDate(String.valueOf(map.get("ENFORCEMENT_DATE"))));
                }
                tblCaseCommonOffSiteInspectionService.saveOrUpdate(fxcjc);
            }else if (caseSource == 1) {
                List<TblCaseCommonInspection> xcjcList = tblCaseCommonInspectionService.list(query);
                TblCaseCommonInspection xcjc = new TblCaseCommonInspection(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                if (xcjcList.size() > 0) {
                    xcjc = xcjcList.get(0);
                }
                xcjc.setInspectionCode(String.valueOf(map.get("CASE_CODE")));
                xcjc.setInspectionObject(String.valueOf(map.get("NAME")));
                xcjc.setInspectionAddress(StrUtil.cleanBlank(String.valueOf(map.get("INSPECTION_ADDRESS"))));
                xcjc.setInspectionType("04");
                if(map.get("ENFORCEMENT_DATE")!=null){
                    xcjc.setInspectionDate(DateUtil.parseDate(String.valueOf(map.get("ENFORCEMENT_DATE"))));
                }
                tblCaseCommonInspectionService.saveOrUpdate(xcjc);
            } else if (caseSource == 2) {
                List<TblCaseCommonComplain> tsList = tblCaseCommonComplainService.list(query);
                if (StrUtil.isNotBlank(String.valueOf(map.get("TSDH")))) {
                    Map complainMap = tblCaseCommonComplainService.getsByGxsjsj(String.valueOf(map.get("TSDH")));
                    if (complainMap != null) {
                        TblCaseCommonComplain ts = new TblCaseCommonComplain(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                        if (tsList.size() > 0) {
                            ts = tsList.get(0);
                        }

                        if(complainMap.get("complainWorkOrder")!=null){
                            ts.setComplainWorkOrder(String.valueOf(complainMap.get("complainWorkOrder")));
                        }else{
                            Map complainWorkOrderMap = tblCaseCommonComplainService.queryComplainWorkOrder(String.valueOf(complainMap.get("CASE_CODE")));
                            if(complainWorkOrderMap!=null){
                                ts.setComplainWorkOrder(String.valueOf(complainWorkOrderMap.get("gdh")));
                            }
                        }
                        ts.setComplainDate(DateUtil.parseDate(String.valueOf(complainMap.get("complainDate"))));
                        tblCaseCommonComplainService.saveOrUpdate(ts);
                    }
                }else{
                    TblCaseCommonComplain ts = new TblCaseCommonComplain(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                    if(map.get("ENFORCEMENT_DATE")!=null){
                        ts.setComplainDate(DateUtil.parseDate(String.valueOf(map.get("ENFORCEMENT_DATE"))));
                    }
                    log.info("=====tssfj======投诉举报工单号为：" + ts.getCaseId() + "=====开始===");
                    tblCaseCommonComplainService.saveOrUpdate(ts);
                    log.info("=====tssfj======投诉举报工单号为：" + ts.getCaseId() + "=====成功===");
                }
            } else if (caseSource == 3) {//后续处理
                //TODO
            }
            else if (caseSource == 4) {
                List<TblCaseCommonAssign> sjjbList = tblCaseCommonAssignService.list(query);
                Map assignMap = tblCaseCommonAssignService.gesjjbByGxsjsj(String.valueOf(map.get("ID")));
                if (assignMap != null) {
                    TblCaseCommonAssign sjjb = new TblCaseCommonAssign(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                    if (sjjbList.size() > 0) {
                        sjjb = sjjbList.get(0);
                    }
                    sjjb.setAssignName(String.valueOf(assignMap.get("assignName")));
                    if(assignMap.get("assignDate")!=null){
                        sjjb.setAssignDate(DateUtil.parseDate(String.valueOf(assignMap.get("assignDate"))));
                    }
                    tblCaseCommonAssignService.saveOrUpdate(sjjb);
                }
            } else if (caseSource == 5) {
                //移送
                List<TblCaseCommonParallel> sjjbList = tblCaseCommonParallelService.list(query);
                TblCaseCommonParallel sjjb = new TblCaseCommonParallel(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                if (!sjjbList.isEmpty()) {
                    sjjb = sjjbList.get(0);
                }
                //移送日期不能为空，这里可能为空
                if(map.get("ORGANMOVE_DATE")!=null){
                    sjjb.setOrganmoveDate(DateUtil.parseDate(String.valueOf(map.get("ORGANMOVE_DATE"))));
                }
                //移送部门不能为空，这里可能为空
                if(map.get("YJ_MATTER_NAME")!=null){
                    sjjb.setOrganmoveId(String.valueOf(map.get("YJ_MATTER_NAME")));
                }
                tblCaseCommonParallelService.saveOrUpdate(sjjb);
            } else if (caseSource == 6) {
                List<TblCaseCommonMediaExposure> mtbgList = tblCaseCommonMediaExposureService.list(query);
                TblCaseCommonMediaExposure mtbg = new TblCaseCommonMediaExposure(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                if (mtbgList.size() > 0) {
                    mtbg = mtbgList.get(0);
                }
                if(map.get("ENFORCEMENT_DATE")!=null){
                    mtbg.setExposureDate(DateUtil.parseDate(String.valueOf(map.get("ENFORCEMENT_DATE"))));
                }
                tblCaseCommonMediaExposureService.saveOrUpdate(mtbg);
            } else if (caseSource == 7) {
                List<TblCaseCommonElse> elseCaseList = tblCaseCommonElseService.list(query);
                if(elseCaseList.size()>=0){
                    TblCaseCommonElse elseCase  = new TblCaseCommonElse(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
                    tblCaseCommonElseService.saveOrUpdate(elseCase);
                }
            }
        } else {
            throw new RuntimeException("案件来源为空");
        }
        //更新一般案件违法行为信息表
        TblCaseCommonPower power = new TblCaseCommonPower(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("case_Docking_Id", String.valueOf(map.get("ID")));
        List<TblCaseCommonPower> powerList = tblCaseCommonPowerService.list(queryWrapper);
        if (powerList.size() > 0) {
            power = powerList.get(0);
        }
        if (StrUtil.isNotBlank(String.valueOf(map.get("WFXW")))) {
            String wfxw = String.valueOf(map.get("WFXW"));
            if ("未取得《网络预约出租汽车运输证》，变相从事网约车经营活动".equals(wfxw)) {
                power.setPowerCode("C1966600");
            } else if ("未取得《网络预约出租汽车驾驶员证》，擅自从事网约车经营活动".equals(wfxw)) {
                power.setPowerCode("C1966800");
            } else if ("未取得《网络预约出租汽车运输证》，擅自从事网约车经营活动".equals(wfxw)) {
                power.setPowerCode("C1966600");
            } else {
                power.setPowerCode(String.valueOf(map.get("ZQBH")));
            }
            power.setPowerName(wfxw);
        }
        power.setSourceCode("DMQZJNEW");
        tblCaseCommonPowerService.saveOrUpdate(power);

        //一般案件执法人员信息更新，先查询库，如果没有则新增
        List<TblCaseCommonStaff> staffList = new ArrayList<>();
        queryWrapper = new QueryWrapper();
        queryWrapper.eq("case_Docking_Id", String.valueOf(map.get("ID")));
        staffList = tblCaseCommonStaffService.list(queryWrapper);
        if (staffList.size() > 0) {
            for (int i = 0; i < staffList.size(); i++) {
                TblCaseCommonStaff staff = staffList.get(i);
                staff.setSourceCode("DMQZJNEW");
                if (i == 0) {
//                        staff.setIdentityId(String.valueOf(map.get("ZFRY1ID")));
                    staff.setCardCode(String.valueOf(map.get("ZFRY1ID")));
                    staff.setOfficeName(String.valueOf(map.get("ZFRY1MC")));
                } else {
//                        staff.setIdentityId(String.valueOf(map.get("ZFRY2ID")));
                    staff.setCardCode(String.valueOf(map.get("ZFRY2ID")));
                    staff.setOfficeName(String.valueOf(map.get("ZFRY2MC")));
                }
            }
        } else {
            TblCaseCommonStaff staff1 = new TblCaseCommonStaff(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
//                staff1.setIdentityId(String.valueOf(map.get("ZFRY1ID")));
            staff1.setCardCode(String.valueOf(map.get("ZFRY1ID")));
            staff1.setOfficeName(String.valueOf(map.get("ZFRY1MC")));
            staff1.setSourceCode("DMQZJNEW");
            staffList.add(staff1);
            TblCaseCommonStaff staff2 = new TblCaseCommonStaff(String.valueOf(map.get("CASE_CODE")), Integer.valueOf(String.valueOf(map.get("INFO_SOURCE"))), String.valueOf(map.get("ID")));
//                staff2.setIdentityId(String.valueOf(map.get("ZFRY2ID")));
            staff2.setCardCode(String.valueOf(map.get("ZFRY2ID")));
            staff2.setOfficeName(String.valueOf(map.get("ZFRY2MC")));
            staff2.setSourceCode("DMQZJNEW");
            staffList.add(staff2);
        }
        tblCaseCommonStaffService.saveOrUpdateBatch(staffList);

        strToDateMap(map);

        tblCaseCommonBasic = BeanUtil.fillBeanWithMap(map, tblCaseCommonBasic, true, CopyOptions.create().ignoreCase().ignoreNullValue());
        tblCaseCommonBasic.setSourceCode("DMQZJNEW");
        //案件来源被原sql结果集覆盖，此处重新赋值
        tblCaseCommonBasic.setCaseSource(caseSource);
        if ("2".equals(tblCaseCommonBasic.getIsConfisProperty())) {
            tblCaseCommonBasic.setConfiscateProMon("物品");
        }
        tblCaseCommonBasic.setIsDtain(0);

        //设置默认的 部门ID 和部门名称 总队下的 都默认总队
        if (!"733".equals(tblCaseCommonBasic.getOrganId()) &&//怀柔区交通局
                "734".equals(tblCaseCommonBasic.getOrganId()) &&//平谷区交通局
                !"738".equals(tblCaseCommonBasic.getOrganId()) &&//房山区交通局
                !"740".equals(tblCaseCommonBasic.getOrganId()) &&//顺义区交通局
                !"741".equals(tblCaseCommonBasic.getOrganId()) &&//昌平区交通局
                !"742".equals(tblCaseCommonBasic.getOrganId()) &&//大兴区交通局
                !"737".equals(tblCaseCommonBasic.getOrganId()) &&//门头沟区交通局
                !"736".equals(tblCaseCommonBasic.getOrganId()) &&//延庆区交通局
                !"735".equals(tblCaseCommonBasic.getOrganId()) &&//密云区交通局
                !"739".equals(tblCaseCommonBasic.getOrganId())) {//通州区交通委员会
            //装载数据来源部门id
            tblCaseCommonBasic.setOrganId("119");
            //数据来源部门名称
            tblCaseCommonBasic.setOrganName("北京市交通运输综合执法总队");
        }
        //由于WGS84和CGCS2000坐标系差异极小（毫米级），实际应用中通常视为等同
        if (StrUtil.isBlank(tblCaseCommonBasic.getLongitude()) && StrUtil.isBlank(tblCaseCommonBasic.getLatitude())
                && !"null".equals(tblCaseCommonBasic.getLongitude()) && !"null".equals(tblCaseCommonBasic.getLatitude())) {
            double[] result = CoordinateTransform.transformBD09ToWGS84(
                    Double.valueOf(tblCaseCommonBasic.getLongitude()),  // 百度经度
                    Double.valueOf(tblCaseCommonBasic.getLatitude())  // 百度纬度
            );
            if (result.length > 1) {
                tblCaseCommonBasic.setLongitude(String.valueOf(result[0]));
                tblCaseCommonBasic.setLatitude(String.valueOf(result[1]));
            }
        }

        String organId = tblCaseCommonBasic.getOrganId();
        // 如果经纬度为空且是16个支队时，经纬度字段特殊处理，根据支队ID和支队经纬度的映射表来给经纬度
        if ((StrUtil.isBlank(tblCaseCommonBasic.getLongitude()) || StrUtil.isBlank(tblCaseCommonBasic.getLatitude())
                || "null".equals(tblCaseCommonBasic.getLongitude()) || "null".equals(tblCaseCommonBasic.getLatitude()))
                && MappingPositionTeamConst.POSITION_TEAM_LIST.stream()
                .anyMatch(item -> item.keySet().stream().anyMatch(key -> key.contains(organId)))) {

            Map<String, MappingPositionTeamConst.PositionTeam> targetMap = MappingPositionTeamConst.POSITION_TEAM_LIST.stream()
                    .filter(item -> item.containsKey(organId))
                    .findFirst()
                    .orElse(null);

            if (targetMap != null) {

                MappingPositionTeamConst.PositionTeam value = targetMap.get(organId);
                tblCaseCommonBasic.setLongitude(String.valueOf(value.getLongitude()));
                tblCaseCommonBasic.setLatitude(String.valueOf(value.getLatitude()));

            }
        }


//            tblCaseCommonBasicMapper.deleteById(tblCaseCommonBasic.getCaseCode());
//            tblCaseCommonBasicMapper.insert(tblCaseCommonBasic);
//            log.info("=====tssfj===执行司法局 tblCaseCommonBasic:--"+tblCaseCommonBasic.toString());
        /** 一般案件结案信息 **/
        StringBuffer nameStr = new StringBuffer();
        nameStr.append("关于对当事人");

        //个人 1：GR
        if (tblCaseCommonBasic.getPartyType() != null && 1 == tblCaseCommonBasic.getPartyType()) {
            //当事人为个人 1时，，通过身份证号判断性别，，，不合规的身份证号，不做处理
            if(StrUtil.isNotEmpty(tblCaseCommonBasic.getCitizenCardCode())){
                tblCaseCommonBasic.setCitizenSex(CaseCommonCaseCheckUtil.transformCitizenSex(tblCaseCommonBasic.getCitizenCardType(), tblCaseCommonBasic.getCitizenCardCode()));
                nameStr.append(tblCaseCommonBasic.getCitizenName());
                if(tblCaseCommonBasic.getCitizenSex() ==null){
                    tblCaseCommonBasic.setCitizenSex(1);
                }
            }else{
                tblCaseCommonBasic.setCitizenSex(1);
                tblCaseCommonBasic.setCitizenCardCode("00");
            }

            tblCaseCommonBasic.setCitizenAddress("北京市");
        }   //法人 2：QY
        else if (tblCaseCommonBasic.getPartyType() != null && 2 == tblCaseCommonBasic.getPartyType()) {
            nameStr.append(tblCaseCommonBasic.getPrincipal());
            tblCaseCommonBasic.setOrganizationCodeType("01");
            String zcxsbmStr = String.valueOf(map.get("ZCXSBM"));
            if (StrUtil.isBlank(zcxsbmStr)) {
                tblCaseCommonBasic.setPrincipalType("9900");
            } else {
                tblCaseCommonBasic.setPrincipalType(zcxsbmStr);
            }

            tblCaseCommonBasic.setAddress("北京市");

        }      //非法人组织 3：NON_COR_ORG
        else if (tblCaseCommonBasic.getPartyType() != null && 3 == tblCaseCommonBasic.getPartyType()) {
            nameStr.append(tblCaseCommonBasic.getOtherOrganCompanyName());
            tblCaseCommonBasic.setOrganizationCodeType("01");
            String zcxsbmStr = String.valueOf(map.get("ZCXSBM"));
            if (StrUtil.isBlank(zcxsbmStr)) {
                tblCaseCommonBasic.setOtherOrganType("9900");
            } else {
                tblCaseCommonBasic.setOtherOrganType(zcxsbmStr);
            }

            tblCaseCommonBasic.setOtherOrganAddress("北京市");

        }  //个体工商户 4：INDIV_BUSI
        else if (tblCaseCommonBasic.getPartyType() != null && 4 == tblCaseCommonBasic.getPartyType()) {
            nameStr.append(tblCaseCommonBasic.getOtherOrganCompanyName());
            String zcxsbmStr = String.valueOf(map.get("ZCXSBM"));
            tblCaseCommonBasic.setSelfemployedCompoase("01");
            if (StrUtil.isBlank(zcxsbmStr)) {
                tblCaseCommonBasic.setSelfemployedType("9900");
            } else {
                tblCaseCommonBasic.setSelfemployedType(zcxsbmStr);
            }
            tblCaseCommonBasic.setSelfemployedAddress("北京市");

        } else {
            tblCaseCommonBasic.setPartyType(9);
            tblCaseCommonBasic.setOtherContent(null);
        }
//
//                if ("2".equals(tblCaseCommonBasic.getPartyType())) {
//                    nameStr.append(tblCaseCommonBasic.getCompanyName());
//                } else {
//                    //当事人为个人 1时，，通过身份证号判断性别，，，不合规的身份证号，不做处理
//                    if (tblCaseCommonBasic.getCitizenCardCode() == null || !tblCaseCommonBasic.getCitizenCardCode().matches("\\d{17}[\\dXx]")) {
//                        log.error("请提供有效的18位身份证号码");
//                    }else{
//                        tblCaseCommonBasic.setCitizenSex(getGender(tblCaseCommonBasic.getCitizenCardCode()));
//                    }
//                    nameStr.append(tblCaseCommonBasic.getCitizenName());
//                }

        nameStr.append("违反" + tblCaseCommonBasic.getIllegalEvidence() + "问题");
        tblCaseCommonBasic.setName(nameStr.toString());
        tblCaseCommonBasic.setCreateDate(new Date());
        tblCaseCommonBasic.setUpdateDate(new Date());

        //处理法制审核人员复制一条数据
        if(map.get("is_Legal_Review")!=null && "1".equals(String.valueOf(map.get("is_Legal_Review")))){
            QueryWrapper fzshquery = new QueryWrapper();
            fzshquery.eq("CASE_ID", String.valueOf(map.get("ID")));
            List<TblCaseCommonStaffFzsh> fzshList = tblCaseCommonStaffFzshService.list(fzshquery);
            if(fzshList.size()==1){
                TblCaseCommonStaffFzsh fzsh = fzshList.get(0);
                fzsh.setId(IdUtil.simpleUUID());
                if("2".equals(fzsh.getType())){
                    fzsh.setType("1");
                }else{
                    fzsh.setType("2");
                }
                tblCaseCommonStaffFzshService.save(fzsh);
            }
        }
//                        log.info("【处理完的的ID】：" + String.valueOf(map.get("ID")));

        tblCaseCommonService.saveOrUpdate(tblCaseCommonBasic);
    }

    @Override
    public ResultData pushGxsjsjCaseByCaseId(String dddh) {
        log.info("=====单条推送，案件编号为：" + dddh);
        String jckssj = "2020-01-01 00:00:00";
        List<Map> datamap = zfxwLaxxMapper.pushGxsjsjCaseByCaseId(dddh, jckssj);
        if(datamap.isEmpty()) {
            throw new RuntimeException("未查询到数据");
        }
        Map map = datamap.get(0);
        processData(map);
        return new ResultData(dddh, "单条推送成功！");
    }

    /**
     * @description: 处理map中的时间字段
     * @author 徐明志
     * @date 2025/3/8 12:23
     * @version 1.0
     */
    public Map strToDateMap(Map map) {
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("FILING_DATE")))) {
                map.put("FILING_DATE", DateUtil.parse(String.valueOf(map.get("FILING_DATE")), "yyyy年MM月dd日"));
            } else {
                map.remove("FILING_DATE");
            }
        } catch (Exception e) {
            map.remove("FILING_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENFORCEMENT_DATE")))) {
                map.put("ENFORCEMENT_DATE", DateUtil.parse(String.valueOf(map.get("ENFORCEMENT_DATE"))));
            } else {
                map.remove("ENFORCEMENT_DATE");
            }
        } catch (Exception e) {
            map.remove("ENFORCEMENT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("REGISTRANT_DATE")))) {
                map.put("REGISTRANT_DATE", DateUtil.parse(String.valueOf(map.get("REGISTRANT_DATE"))));
            } else {
                map.remove("REGISTRANT_DATE");
            }
        } catch (Exception e) {
            map.remove("REGISTRANT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("FILING_DATE")))) {
                map.put("FILING_DATE", DateUtil.parse(String.valueOf(map.get("FILING_DATE"))));
            } else {
                map.remove("FILING_DATE");
            }
        } catch (Exception e) {
            map.remove("FILING_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("SURVEY_END_DATE")))) {
                map.put("SURVEY_END_DATE", DateUtil.parse(String.valueOf(map.get("SURVEY_END_DATE"))));
            } else {
                map.remove("SURVEY_END_DATE");
            }
        } catch (Exception e) {
            map.remove("SURVEY_END_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("INFORMINGBOOK_DELIVERY_DATE")))) {
                map.put("INFORMINGBOOK_DELIVERY_DATE", DateUtil.parse(String.valueOf(map.get("INFORMINGBOOK_DELIVERY_DATE"))));
            } else {
                map.remove("INFORMINGBOOK_DELIVERY_DATE");
            }
        } catch (Exception e) {
            map.remove("INFORMINGBOOK_DELIVERY_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("HEARING_DATE")))) {
                map.put("HEARING_DATE", DateUtil.parse(String.valueOf(map.get("HEARING_DATE"))));
            } else {
                map.remove("HEARING_DATE");
            }
        } catch (Exception e) {
            map.remove("HEARING_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("HEARING_HOLD_DATE")))) {
                map.put("HEARING_HOLD_DATE", DateUtil.parse(String.valueOf(map.get("HEARING_HOLD_DATE"))));
            } else {
                map.remove("HEARING_HOLD_DATE");
            }
        } catch (Exception e) {
            map.remove("HEARING_HOLD_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("CORRECT_ENDDATE")))) {
                map.put("CORRECT_ENDDATE", DateUtil.parse(String.valueOf(map.get("CORRECT_ENDDATE"))));
            } else {
                map.remove("CORRECT_ENDDATE");
            }
        } catch (Exception e) {
            map.remove("CORRECT_ENDDATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("COLLECTIVE_DISCUSSION_DATE")))) {
                map.put("COLLECTIVE_DISCUSSION_DATE", DateUtil.parse(String.valueOf(map.get("COLLECTIVE_DISCUSSION_DATE"))));
            } else {
                map.remove("COLLECTIVE_DISCUSSION_DATE");
            }
        } catch (Exception e) {
            map.remove("COLLECTIVE_DISCUSSION_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("LEGAL_EXAMINA_DATE")))) {
                map.put("LEGAL_EXAMINA_DATE", DateUtil.parse(String.valueOf(map.get("LEGAL_EXAMINA_DATE"))));
            } else {
                map.remove("LEGAL_EXAMINA_DATE");
            }
        } catch (Exception e) {
            map.remove("LEGAL_EXAMINA_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("CLOSED_DATE")))) {
                map.put("CLOSED_DATE", DateUtil.parse(String.valueOf(map.get("CLOSED_DATE"))));
            } else {
                map.remove("CLOSED_DATE");
            }
        } catch (Exception e) {
            map.remove("CLOSED_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("PUNISHMENT_DATE")))) {
                map.put("PUNISHMENT_DATE", DateUtil.parse(String.valueOf(map.get("PUNISHMENT_DATE"))));
            } else {
                map.remove("PUNISHMENT_DATE");
            }
        } catch (Exception e) {
            map.remove("PUNISHMENT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("PD_SENT_DATE")))) {
                map.put("PD_SENT_DATE", DateUtil.parse(String.valueOf(map.get("PD_SENT_DATE"))));
            } else {
                map.remove("PD_SENT_DATE");
            }
        } catch (Exception e) {
            map.remove("PD_SENT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("PP_SENT_DATE")))) {
                map.put("PP_SENT_DATE", DateUtil.parse(String.valueOf(map.get("PP_SENT_DATE"))));
            } else {
                map.remove("PP_SENT_DATE");
            }
        } catch (Exception e) {
            map.remove("PP_SENT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_ORDER_CLOSURE")))) {
                map.put("STARTDATE_ORDER_CLOSURE", DateUtil.parse(String.valueOf(map.get("STARTDATE_ORDER_CLOSURE"))));
            } else {
                map.remove("STARTDATE_ORDER_CLOSURE");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_ORDER_CLOSURE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_ORDER_CLOSURE")))) {
                map.put("ENDDATE_ORDER_CLOSURE", DateUtil.parse(String.valueOf(map.get("ENDDATE_ORDER_CLOSURE"))));
            } else {
                map.remove("ENDDATE_ORDER_CLOSURE");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_ORDER_CLOSURE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_LIMIT_BUSINESS")))) {
                map.put("STARTDATE_LIMIT_BUSINESS", DateUtil.parse(String.valueOf(map.get("STARTDATE_LIMIT_BUSINESS"))));
            } else {
                map.remove("STARTDATE_LIMIT_BUSINESS");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_LIMIT_BUSINESS");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_LIMIT_BUSINESS")))) {
                map.put("ENDDATE_LIMIT_BUSINESS", DateUtil.parse(String.valueOf(map.get("ENDDATE_LIMIT_BUSINESS"))));
            } else {
                map.remove("ENDDATE_LIMIT_BUSINESS");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_LIMIT_BUSINESS");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_ORDER_CLOSURE")))) {
                map.put("STARTDATE_ORDER_CLOSURE", DateUtil.parse(String.valueOf(map.get("STARTDATE_ORDER_CLOSURE"))));
            } else {
                map.remove("STARTDATE_ORDER_CLOSURE");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_ORDER_CLOSURE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_ORDER_CLOSURE")))) {
                map.put("ENDDATE_ORDER_CLOSURE", DateUtil.parse(String.valueOf(map.get("ENDDATE_ORDER_CLOSURE"))));
            } else {
                map.remove("ENDDATE_ORDER_CLOSURE");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_ORDER_CLOSURE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("PARTY_ACTIVE_PERFOR_DATE")))) {
                map.put("PARTY_ACTIVE_PERFOR_DATE", DateUtil.parse(String.valueOf(map.get("PARTY_ACTIVE_PERFOR_DATE"))));
            } else {
                map.remove("PARTY_ACTIVE_PERFOR_DATE");
            }
        } catch (Exception e) {
            map.remove("PARTY_ACTIVE_PERFOR_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ORGAN_ENFORCEMENT_DATE")))) {
                map.put("ORGAN_ENFORCEMENT_DATE", DateUtil.parse(String.valueOf(map.get("ORGAN_ENFORCEMENT_DATE"))));
            } else {
                map.remove("ORGAN_ENFORCEMENT_DATE");
            }
        } catch (Exception e) {
            map.remove("ORGAN_ENFORCEMENT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("COURT_ACTUAL_EXE_DATE")))) {
                map.put("COURT_ACTUAL_EXE_DATE", DateUtil.parse(String.valueOf(map.get("COURT_ACTUAL_EXE_DATE"))));
            } else {
                map.remove("COURT_ACTUAL_EXE_DATE");
            }
        } catch (Exception e) {
            map.remove("COURT_ACTUAL_EXE_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("CREATE_DATE")))) {
                map.put("CREATE_DATE", DateUtil.parse(String.valueOf(map.get("CREATE_DATE"))));
            } else {
                map.remove("CREATE_DATE");
            }
        } catch (Exception e) {
            map.remove("CREATE_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("UPDATE_DATE")))) {
                map.put("UPDATE_DATE", DateUtil.parse(String.valueOf(map.get("UPDATE_DATE"))));
            } else {
                map.remove("UPDATE_DATE");
            }
        } catch (Exception e) {
            map.remove("UPDATE_DATE");
        }

        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("HEARING_INFORM_DATE")))) {
                map.put("HEARING_INFORM_DATE", DateUtil.parse(String.valueOf(map.get("HEARING_INFORM_DATE"))));
            } else {
                map.remove("HEARING_INFORM_DATE");
            }
        } catch (Exception e) {
            map.remove("HEARING_INFORM_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("HEARING_TICE_DATE")))) {
                map.put("HEARING_TICE_DATE", DateUtil.parse(String.valueOf(map.get("HEARING_TICE_DATE"))));
            } else {
                map.remove("HEARING_TICE_DATE");
            }
        } catch (Exception e) {
            map.remove("HEARING_TICE_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ORDERCORRECT_TIC_DATE")))) {
                map.put("ORDERCORRECT_TIC_DATE", DateUtil.parse(String.valueOf(map.get("ORDERCORRECT_TIC_DATE"))));
            } else {
                map.remove("ORDERCORRECT_TIC_DATE");
            }
        } catch (Exception e) {
            map.remove("ORDERCORRECT_TIC_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ORDERCORRECT_HOST_RECEIPT_DATE")))) {
                map.put("ORDERCORRECT_HOST_RECEIPT_DATE", DateUtil.parse(String.valueOf(map.get("ORDERCORRECT_HOST_RECEIPT_DATE"))));
            } else {
                map.remove("ORDERCORRECT_HOST_RECEIPT_DATE");
            }
        } catch (Exception e) {
            map.remove("ORDERCORRECT_HOST_RECEIPT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ORDERCORRECT_LIMI_CORRECT_DATE")))) {
                map.put("ORDERCORRECT_LIMI_CORRECT_DATE", DateUtil.parse(String.valueOf(map.get("ORDERCORRECT_LIMI_CORRECT_DATE"))));
            } else {
                map.remove("ORDERCORRECT_LIMI_CORRECT_DATE");
            }
        } catch (Exception e) {
            map.remove("ORDERCORRECT_LIMI_CORRECT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("CORRECT_STARTDATE")))) {
                map.put("CORRECT_STARTDATE", DateUtil.parse(String.valueOf(map.get("CORRECT_STARTDATE"))));
            } else {
                map.remove("CORRECT_STARTDATE");
            }
        } catch (Exception e) {
            map.remove("CORRECT_STARTDATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("CORRECT_DATE")))) {
                map.put("CORRECT_DATE", DateUtil.parse(String.valueOf(map.get("CORRECT_DATE"))));
            } else {
                map.remove("CORRECT_DATE");
            }
        } catch (Exception e) {
            map.remove("CORRECT_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_WITHHOLD")))) {
                map.put("STARTDATE_WITHHOLD", DateUtil.parse(String.valueOf(map.get("STARTDATE_WITHHOLD"))));
            } else {
                map.remove("STARTDATE_WITHHOLD");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_WITHHOLD");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_WITHHOLD")))) {
                map.put("ENDDATE_WITHHOLD", DateUtil.parse(String.valueOf(map.get("ENDDATE_WITHHOLD"))));
            } else {
                map.remove("ENDDATE_WITHHOLD");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_WITHHOLD");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_DETAIN")))) {
                map.put("STARTDATE_DETAIN", DateUtil.parse(String.valueOf(map.get("STARTDATE_DETAIN"))));
            } else {
                map.remove("STARTDATE_DETAIN");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_DETAIN");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_DETAIN")))) {
                map.put("ENDDATE_DETAIN", DateUtil.parse(String.valueOf(map.get("ENDDATE_DETAIN"))));
            } else {
                map.remove("ENDDATE_DETAIN");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_DETAIN");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("STARTDATE_LIMIT_PRODUCE")))) {
                map.put("STARTDATE_LIMIT_PRODUCE", DateUtil.parse(String.valueOf(map.get("STARTDATE_LIMIT_PRODUCE"))));
            } else {
                map.remove("STARTDATE_LIMIT_PRODUCE");
            }
        } catch (Exception e) {
            map.remove("STARTDATE_LIMIT_PRODUCE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ENDDATE_LIMIT_PRODUCE")))) {
                map.put("ENDDATE_LIMIT_PRODUCE", DateUtil.parse(String.valueOf(map.get("ENDDATE_LIMIT_PRODUCE"))));
            } else {
                map.remove("ENDDATE_LIMIT_PRODUCE");
            }
        } catch (Exception e) {
            map.remove("ENDDATE_LIMIT_PRODUCE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("LOWER_GRADE_DATE")))) {
                map.put("LOWER_GRADE_DATE", DateUtil.parse(String.valueOf(map.get("LOWER_GRADE_DATE"))));
            } else {
                map.remove("LOWER_GRADE_DATE");
            }
        } catch (Exception e) {
            map.remove("LOWER_GRADE_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("ORDER_SHUT_DATE")))) {
                map.put("ORDER_SHUT_DATE", DateUtil.parse(String.valueOf(map.get("ORDER_SHUT_DATE"))));
            } else {
                map.remove("ORDER_SHUT_DATE");
            }
        } catch (Exception e) {
            map.remove("ORDER_SHUT_DATE");
        }


        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("UNDERTAKER_DATE")))) {
                map.put("UNDERTAKER_DATE", DateUtil.parse(String.valueOf(map.get("UNDERTAKER_DATE"))));
            } else {
                map.remove("UNDERTAKER_DATE");
            }
        } catch (Exception e) {
            map.remove("UNDERTAKER_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("RESPONSIBLE_DATE")))) {
                map.put("RESPONSIBLE_DATE", DateUtil.parse(String.valueOf(map.get("RESPONSIBLE_DATE"))));
            } else {
                map.remove("RESPONSIBLE_DATE");
            }
        } catch (Exception e) {
            map.remove("RESPONSIBLE_DATE");
        }
        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("REVOKE_REGISTER_DATE")))) {
                map.put("REVOKE_REGISTER_DATE", DateUtil.parse(String.valueOf(map.get("REVOKE_REGISTER_DATE"))));
            } else {
                map.remove("REVOKE_REGISTER_DATE");
            }
        } catch (Exception e) {
            map.remove("REVOKE_REGISTER_DATE");
        }

        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("END_DATE")))) {
                map.put("END_DATE", DateUtil.parse(String.valueOf(map.get("END_DATE"))));
            } else {
                map.remove("END_DATE");
            }
        } catch (Exception e) {
            map.remove("END_DATE");
        }

        try {
            if (StrUtil.isNotBlank(String.valueOf(map.get("APPROVED_DATE")))) {
                map.put("APPROVED_DATE", DateUtil.parse(String.valueOf(map.get("APPROVED_DATE"))));
            } else {
                map.remove("APPROVED_DATE");
            }
        } catch (Exception e) {
            map.remove("APPROVED_DATE");
        }

        return map;
    }
}
