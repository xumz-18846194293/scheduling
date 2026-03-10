package com.bdsoft.dataTransformation.complaint.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.complaint.entity.WfxwTsdjDp;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdjQzj;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjQzjService;
import com.bdsoft.dataTransformation.complaint.mapper.ZfxwTsdjQzjMapper;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Administrator
 * @description 针对表【ZFXW_TSDJ(执法行为_投诉登记)】的数据库操作Service实现
 * @createDate 2022-11-28 16:08:59
 */
@Service
@DS("slave_4")
public class ZfxwTsdjQzjServiceImpl extends ServiceImpl<ZfxwTsdjQzjMapper, ZfxwTsdjQzj>
        implements ZfxwTsdjQzjService {

    @Autowired
    private ZfxwTsdjService zfxwTsdjService;

    /**
     * 同步全量投诉数据
     */
    @Override
    public void setZfxwTsdjbQzj() {
        List<ZfxwTsdjQzj> tsdjQzjList = this.list();
        tsdjQzjList = doWithList(tsdjQzjList);
        setZfxwTsdjbQzj(tsdjQzjList);
    }

    /**
     * 同步一天的投诉数据
     */
    @Override
    public void setZfxwTsdjbQzjEveryDay() {
        LambdaQueryWrapper<ZfxwTsdjQzj> wrapper = Wrappers.lambdaQuery();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        //当天0点
        wrapper.ge(ZfxwTsdjQzj::getCreateTime, calendar.getTime());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(Calendar.HOUR_OF_DAY, 0);
        calendar2.set(Calendar.MINUTE, 0);
        calendar2.set(Calendar.SECOND, 0);
        calendar2.add(Calendar.DATE, 1);
        //第二天0点
        wrapper.le(ZfxwTsdjQzj::getCreateTime, calendar2.getTime());
        List<ZfxwTsdjQzj> tsdjQzjList = this.list(wrapper);
        tsdjQzjList = doWithList(tsdjQzjList);
        setZfxwTsdjbQzj(tsdjQzjList);
    }

    /**
     * 前置机投诉数据融合入库
     *
     * @param tsdjQzjList
     */
    private void setZfxwTsdjbQzj(List<ZfxwTsdjQzj> tsdjQzjList) {
        List<ZfxwTsdj> tsdjList = BeanUtil.copyToList(tsdjQzjList, ZfxwTsdj.class, null);
        tsdjList.stream().forEach(tsdj -> {
            //处理意见信息
            tsdj.setClyjxx(tsdj.getClyj());
            //处理日期,
            handleDjrq(tsdj);
            //处理投诉来源名称
            handleTslybm(tsdj);
            //处理支队
            handleZdid(tsdj);
            //处理投诉类别
            handleTslbbm(tsdj);
            //处理所属重点区域
            handleSszdqy(tsdj);
            //处理行业类别
            handleHylbbm(tsdj);
            //处理投诉标识
            handleTsbs(tsdj);
        });
        zfxwTsdjService.deleteAndSaveData(tsdjList);
    }

    /**
     * 处理投诉标识
     *
     * @param tsdj
     */
    private void handleTsbs(ZfxwTsdj tsdj) {
        String tsbs = tsdj.getTsbs();
        if (StrUtil.isEmpty(tsbs)) {
            return;
        }
        switch (tsbs) {
            case "投诉":
                tsdj.setTsbs("1");
                break;
            case "一事多投":
                tsdj.setTsbs("2");
                break;
            case "二次投诉":
                tsdj.setTsbs("3");
                break;
            case "撤诉":
                tsdj.setTsbs("4");
                break;
        }
    }

    /**
     * 处理行业类别
     *
     * @param tsdj
     */
    private void handleHylbbm(ZfxwTsdj tsdj) {
        //运政行业
        String[] hylbYZ = {"HXY", "FXY", "HWY", "FWY", "HLY", "FLY", "HKY", "FKY", "HHY", "FHY", "HWX", "FWX", "HQX", "FQX", "HZL", "FZL"
                , "HZX", "FZX", "HJP", "FJP", "HSL", "FSL", "HTC", "HKLC", "HXGG", "FXGG"};
        List<String> hylbList = Arrays.asList(hylbYZ);
        if (hylbList.contains(tsdj.getHylbbm())) {
            tsdj.setHybkbm("YZ");
            tsdj.setHybk("运政行业");
            return;
        }
        //路政行业
        String[] hylbLZ = {"GJLZGL", "SFGLGL", "GLYHZY", "GLYJGL", "AQSC", "GLCQWH", "CXYS", "FXCZC"};
        hylbList = Arrays.asList(hylbLZ);
        if (hylbList.contains(tsdj.getHylbbm())) {
            tsdj.setHybkbm("LZ");
            tsdj.setHybk("路政行业");
            return;
        }
        //轨道行业
        String[] hylbGD = {"01", "02", "03", "04", "05", "99"};
        hylbList = Arrays.asList(hylbGD);
        if (hylbList.contains(tsdj.getHylbbm())) {
            tsdj.setHybkbm("GD");
            tsdj.setHybk("轨道行业");
            return;
        }
        //公交行业
        String[] hylbGJ = {"GJHY"};
        hylbList = Arrays.asList(hylbGJ);
        if (hylbList.contains(tsdj.getHylbbm())) {
            tsdj.setHybkbm("GJ");
            tsdj.setHybk("公交行业");
            return;
        }
        //质监行业
        String[] hylbZJ = {"ZJHY"};
        hylbList = Arrays.asList(hylbZJ);
        if (hylbList.contains(tsdj.getHylbbm())) {
            tsdj.setHybkbm("ZJ");
            tsdj.setHybk("质监行业");
            return;
        }
    }

    public static void main(String[] args) {
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        calendar.set(Calendar.HOUR_OF_DAY, 0);
//        calendar.set(Calendar.MINUTE, 0);
//        calendar.set(Calendar.SECOND, 0);
//        System.out.println(DateUtil.formatDateTime(calendar.getTime()));
//        calendar.add(Calendar.DATE, 1);
//        System.out.println(DateUtil.formatDateTime(calendar.getTime()));
        ZfxwTsdj zfxwTsdj = new ZfxwTsdj();
        zfxwTsdj.setScdd("草房北京市第八十中学(管庄分校)");
        zfxwTsdj.setXcdd("(地铁站)");
        handleSszdqy(zfxwTsdj);
        System.out.println(zfxwTsdj.getSszdqy());
    }

    /**
     * 处理所属重点区域
     *
     * @param tsdj
     */
    private static void handleSszdqy(ZfxwTsdj tsdj) {
        String[] qy = {"故宫", "大望路", "草房", "六里桥", "金安桥", "京藏高速", "京哈高速", "京港澳高速", "北京西站", "西二旗", "回龙观", "青年路", "西单", "王府井", "宋家庄", "西直门"};
        Integer indexSc = 0;
        Integer flagSc = null;
        Integer indexXc = 0;
        Integer flagXc = null;
        String sszdqySc = null;
        String sszdqyXc = null;
        for (int i = 0; i < qy.length; i++) {
            if (StrUtil.isNotEmpty(tsdj.getScdd())) {
                int indexofSc = tsdj.getScdd().indexOf(qy[i]);
                if (indexofSc != -1 && (indexSc == null || indexofSc >= indexSc)) {
                    indexSc = indexofSc;
                    flagSc = i;
                }
            }
            if (StrUtil.isNotEmpty(tsdj.getXcdd())) {
                int indexofXc = tsdj.getXcdd().indexOf(qy[i]);
                if (indexofXc != -1 && (indexXc == null || indexofXc >= indexXc)) {
                    indexXc = indexofXc;
                    flagXc = i;
                }
            }
        }
        if (flagSc != null) {
            sszdqySc = qy[flagSc];
        }
        if (flagXc != null) {
            sszdqyXc = qy[flagXc];
        }
        if (sszdqySc == null && sszdqyXc == null) {
            tsdj.setSszdqy("");
        } else if (sszdqySc == null && sszdqyXc != null) {
            tsdj.setSszdqy(sszdqyXc);
        } else {
            tsdj.setSszdqy(sszdqySc);
        }
    }

    /**
     * 处理投诉类别
     *
     * @param tsdj
     */
    private void handleTslbbm(ZfxwTsdj tsdj) {
        String tslbbm = tsdj.getTslbbm();
        if (StrUtil.isEmpty(tslbbm)) {
            return;
        }
        switch (tslbbm) {
            case "APPEAL": {
                tsdj.setTslbbm("complain");
                tsdj.setTslb("投诉诉求");
                break;
            }
            case "REPORT": {
                tsdj.setTslbbm("report");
                tsdj.setTslb("举报检举");
                break;
            }
            case "PRAISE": {
                tsdj.setTslbbm("praise");
                tsdj.setTslb("表扬");
                break;
            }
            case "CRITICISM": {
                tsdj.setTslbbm("suggest");
                tsdj.setTslb("批评建议");
                break;
            }
            default: {
                tsdj.setTslbbm("other");
                tsdj.setTslb("其他");
                break;
            }
        }
    }

    /**
     * 处理支队和所属区域
     *
     * @param tsdj
     */
    private void handleZdid(ZfxwTsdj tsdj) {
        if (StrUtil.isEmpty(tsdj.getZdid())) {
            return;
        }
        switch (tsdj.getZdid()) {
            case "73e3667b45934c31a6c8ddbda8976cec": {
                tsdj.setZdid("158");
                tsdj.setZdmc("违章处");
                break;
            }
            case "e5b323880a3f44c1a1c262f0f26a0f29": {
                tsdj.setZdid("137");
                tsdj.setZdmc("一支队");
                break;
            }
            case "7f83edde9a7445769c1220fb26d6c01f": {
                tsdj.setZdid("150");
                tsdj.setZdmc("三支队");
                tsdj.setSsqy("东城区");
                break;
            }
            case "bc46511e506c48f99a978b4e2e2fe58d": {
                tsdj.setZdid("156");
                tsdj.setZdmc("四支队");
                tsdj.setSsqy("西城区");
                break;
            }
            case "d76a4604145e419bb931ff992542d35f": {
                tsdj.setZdid("162");
                tsdj.setZdmc("五支队");
                tsdj.setSsqy("朝阳区");
                break;
            }
            case "389dd71c503e418f8b3c9552698571d9": {
                tsdj.setZdid("169");
                tsdj.setZdmc("六支队");
                tsdj.setSsqy("海淀区");
                break;
            }
            case "8e24fc9653a54f72a19fceb35364c023": {
                tsdj.setZdid("176");
                tsdj.setZdmc("七支队");
                tsdj.setSsqy("丰台区");
                break;
            }
            case "c76c003139e64fa1bf0049a22bb8ab4e": {
                tsdj.setZdid("183");
                tsdj.setZdmc("八支队");
                tsdj.setSsqy("石景山区");
                break;
            }
            case "b699869266224ba4804b6d2eb6eb012e": {
                tsdj.setZdid("228");
                tsdj.setZdmc("十一支队");
                tsdj.setSsqy("首都国际机场");
                break;
            }
            case "d5ba302fa86f49a5a1c579cebe5881a9": {
                tsdj.setZdid("235");
                tsdj.setZdmc("十二支队");
                tsdj.setSsqy("大兴国际机场");
                break;
            }
            case "e4dd30eb2d7443729b4aa0f5a337838d": {
                tsdj.setZdid("260");
                tsdj.setZdmc("十五支队");
                break;
            }
        }
    }

    /**
     * 处理投诉来源名称
     *
     * @param tsdj
     */
    private void handleTslybm(ZfxwTsdj tsdj) {
        if (StrUtil.isEmpty(tsdj.getTslybm())) {
            return;
        }
        switch (tsdj.getTslybm()) {
            case "01":
                tsdj.setTsly("12345平台");
                break;
            case "02":
                tsdj.setTsly("市政府新房举报平台");
                break;
            case "03":
                tsdj.setTsly("总队承接电话、来访举报");
                break;
            case "04":
                tsdj.setTsly("12328平台");
                break;
            case "05":
                tsdj.setTsly("新闻媒体、网络平台曝光");
                break;
            case "06":
                tsdj.setTsly("领导交办案件");
                break;
            case "99":
                tsdj.setTsly("其他");
                break;
        }
    }

    /**
     * 处理日期
     *
     * @param tsdj
     */
    private void handleDjrq(ZfxwTsdj tsdj) {
        tsdj.setDjrq(StrUtil.isNotEmpty(tsdj.getDjrq()) ? tsdj.getDjrq().replace(" ", "")
                .replace(":", "")
                .replace("-", "") : tsdj.getDjrq());
        tsdj.setScsj(StrUtil.isNotEmpty(tsdj.getScsj()) ? tsdj.getScsj().replace(" ", "")
                .replace(":", "")
                .replace("-", "") : tsdj.getScsj());
        tsdj.setSjfssj(StrUtil.isNotEmpty(tsdj.getSjfssj()) ? tsdj.getSjfssj().replace(" ", "")
                .replace(":", "")
                .replace("-", "") : tsdj.getSjfssj());
    }

    /**
     * 处理查询出的前置机数据
     *
     * @param list
     * @return
     */
    private List<ZfxwTsdjQzj> doWithList(List<ZfxwTsdjQzj> list) {
        if (!CollectionUtil.isEmpty(list)) {
            String gdh;
            String djcllsh;
            for (ZfxwTsdjQzj one : list) {
                // 为了和处罚表关联，交换这两个数据，用djcllsh关联
                if ("ZFXTBAXT".equals(one.getSysCode())) {
                    gdh = one.getDjcllsh();
                    djcllsh = one.getGdh();
                    one.setGdh(gdh);
                    one.setDjcllsh(djcllsh);
                }
            }
        }
        return list;
    }
}




