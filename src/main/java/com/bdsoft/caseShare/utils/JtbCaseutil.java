package com.bdsoft.caseShare.utils;

import cn.hutool.core.util.StrUtil;
import com.google.common.base.Joiner;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author pc
 * 交通部案件信息数据处理
 */
public class JtbCaseutil {
    /**
     * 根据身份证号判断性别
     *
     * @param idNumber
     * @return
     */
    public static String judgeGender(String idNumber) {
        if (idNumber == null || idNumber.length() == 0) {
            return "";
        }
        if (idNumber.length() != 18 && idNumber.length() != 15) {
            return "";
        }
        int gender = 0;
        if (idNumber.length() == 18) {
            //如果身份证号18位，取身份证号倒数第二位
            char c = idNumber.charAt(idNumber.length() - 2);
            gender = Integer.parseInt(String.valueOf(c));
        } else {
            //如果身份证号15位，取身份证号最后一位
            char c = idNumber.charAt(idNumber.length() - 1);
            gender = Integer.parseInt(String.valueOf(c));
        }
        System.out.println("gender = " + gender);
        if (gender % 2 == 1) {
            return "男";
        } else {
            return "女";
        }
    }

    /**
     * 根据身份证的号码算出当前身份证持有者的年龄countAge
     *
     * @return
     */
    public static int countAge(String idNumber) {
        if (idNumber == null || idNumber.length() == 0) {
            return 0;
        }
        if (idNumber.length() != 18 && idNumber.length() != 15) {
            return 0;
        }
        String year;
        String yue;
        String day;
        if (idNumber.length() == 18) {
            year = idNumber.substring(6).substring(0, 4);// 得到年份
            yue = idNumber.substring(10).substring(0, 2);// 得到月份
            day = idNumber.substring(12).substring(0, 2);//得到日
        } else {
            year = "19" + idNumber.substring(6, 8);// 年份
            yue = idNumber.substring(8, 10);// 月份
            day = idNumber.substring(10, 12);//日
        }
        Date date = new Date();// 得到当前的系统时间
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String fyear = format.format(date).substring(0, 4);// 当前年份
        String fyue = format.format(date).substring(5, 7);// 月份
        String fday = format.format(date).substring(8, 10);//
        int age = 0;
        if (Integer.parseInt(yue) == Integer.parseInt(fyue)) {//如果月份相同
            if (Integer.parseInt(day) <= Integer.parseInt(fday)) {//说明已经过了生日或者今天是生日
                age = Integer.parseInt(fyear) - Integer.parseInt(year);
            } else {
                age = Integer.parseInt(fyear) - Integer.parseInt(year) - 1;
            }
        } else {

            if (Integer.parseInt(yue) < Integer.parseInt(fyue)) {
                //如果当前月份大于出生月份
                age = Integer.parseInt(fyear) - Integer.parseInt(year);
            } else {
                //如果当前月份小于出生月份,说明生日还没过
                age = Integer.parseInt(fyear) - Integer.parseInt(year) - 1;
            }
        }
        return age;
    }

    /**
     * 转换处罚方式
     *
     * @param punishWayCode JG	警告 DCJG	当场警告
     *                      YBJG	一般警告 FK	罚款 QT	其他
     *                      TBPP	通报批评
     *                      DXXKZJ	吊销许可证或营业执照
     *                      ZLTCTY	责令停产停业
     *                      MSWFSD	没收违法所得
     *                      ZKXKZ	暂扣许可证件
     *                      JDZZDJ	降低资质等级
     *                      XZKZHD	限制开展生产经营活动
     *                      XZCY	限制从业
     *                      XZJL	行政拘留
     *                      MSFFCW	没收非法财物
     *                      ZLGB	责令关闭
     * @return String      警告	    01	    吊销许可证件	08
     * 通报批评	02	    限制开展生产经营活动	09
     * 罚款	    03	    责令停产停业	10
     * 没收违法所得	04	责令关闭	11
     * 没收非法财物	05	限制从业	12
     * 暂扣许可证件	06	行政拘留	13
     * 降低资质等级	07	法律、行政法规规定的其他行政处罚	99
     */
    public static String transPunishWay(String punishWayCode) {
        Set<String> newCode = new HashSet<>();
        if (!StrUtil.isEmptyIfStr(punishWayCode)) {
            if (punishWayCode.contains("JG") || punishWayCode.contains("YBJG") || punishWayCode.contains("DCJG") || punishWayCode.contains("警告")) {
                newCode.add("01");
            }
            if (punishWayCode.contains("TBPP")) {
                newCode.add("02");
            }
            if (punishWayCode.contains("FK") || punishWayCode.contains("罚款")) {
                newCode.add("03");
            }
            if (punishWayCode.contains("MSWFSD")) {
                newCode.add("04");
            }
            if (punishWayCode.contains("MSFFCW")) {
                newCode.add("05");
            }
            if (punishWayCode.contains("ZKXKZ")) {
                newCode.add("06");
            }
            if (punishWayCode.contains("JDZZDJ")) {
                newCode.add("07");
            }
            if (punishWayCode.contains("DXXKZJ")) {
                newCode.add("08");
            }
            if (punishWayCode.contains("XZKZHD")) {
                newCode.add("09");
            }
            if (punishWayCode.contains("ZLTCTY")) {
                newCode.add("10");
            }
            if (punishWayCode.contains("ZLGB")) {
                newCode.add("11");
            }
            if (punishWayCode.contains("XZCY")) {
                newCode.add("12");
            }
            if (punishWayCode.contains("XZJL")) {
                newCode.add("13");
            }
            if (punishWayCode != null && punishWayCode != "" && newCode.size() == 0) {
                newCode.add("99");
            }
        }
        return Joiner.on(",").join(newCode);
    }

    /**
     * 执法业务领域(截取交通运输综合行政执法违法行为代码的第5、6位
     *
     * @param jtbWfxwbm     交通运输综合行政执法违法行为代码
     * @return String
     */
    public static String getLawArea(String jtbWfxwbm) {
        // 截取5、6位作为领域码
        if (StrUtil.isNotBlank(jtbWfxwbm) && jtbWfxwbm.length() >= 6) {
            // 从索引4截取到索引5（不包括6）
            return jtbWfxwbm.substring(4, 6);
        }
        return StrUtil.EMPTY;
    }

    /**
     * 结案原因
     *
     * @param caseResultCode 案件结果编码
     * @param caseResult     案件结果
     * @return String 1	决定撤销立案
     * 2	作出不予行政处罚决定
     * 3	作出行政处罚等行政处理决定，且已执行完毕
     * 4	人民法院已受理强制执行
     * 5	因执行标的灭失、被执行人死亡、被执行单位注销等客观原因导致无法执行或者无需执行
     * 6	案件移送有管辖权的行政机关或者司法机关
     */

    public static String getCaseEndReason(String caseResultCode, String caseResult) {
        String res = StrUtil.EMPTY;
        if (caseResult != "" && caseResult.contains("不予立案")) {
            res = "1";
        } else if (caseResult != "" && caseResult.contains("不予处罚结案")) {
            res = "2";
        } else if (caseResult != "" && caseResult.contains("处罚结案") && !caseResult.contains("不予处罚结案")) {
            res = "3";
        }
        return res;
    }

    /**
     * 处罚决定
     *
     * @param caseResultCode 案件结果编码
     * @param caseResult     案件结果
     * @return String 予以行政处罚	10
     * 不予行政处罚	20
     * 违法行为涉嫌犯罪，移送司法机关	30
     */
    public static String getDecisionOfPunishment(String caseResultCode, String caseResult) {
        String res = StrUtil.EMPTY;
//        if (caseResultCode != "" && caseResultCode.contains("BYLA")) {
//            res = "20";
//        } else if (caseResultCode != "" && caseResultCode.contains("XA")) {
//            res = "20";
//        } else if (caseResultCode != "" && caseResultCode.contains("BYCFJA")) {
//            res = "20";
//        } else if (caseResultCode != "" && caseResultCode.contains("CFJA")) {
//            res = "10";
//        } else if (caseResultCode != "" && caseResultCode.contains("TZDC")) {
//            res = "20";
//        }
        if (caseResult != "" && caseResult.contains("不予立案")) {
            res = "20";
        } else if (caseResult != "" && caseResult.contains("不予处罚结案")) {
            res = "20";
        } else if (caseResult != "" && caseResult.contains("中止调查")) {
            res = "20";
        } else if (caseResult != "" && caseResult.contains("处罚结案") && !caseResult.contains("不予处罚结案")) {
            res = "10";
        }
        return res;
    }

    /**
     * 罚款缴纳方式
     *
     * @param paymentType 罚款缴纳方式
     * @return String (01)指定银行缴纳、(02)电子执法系统缴纳、(03)现场缴纳
     */
    public static String getPaymentType(String paymentType) {
        String res = "";
        if (paymentType != null) {
            switch (paymentType) {
                case "01":
                    res = "指定银行缴纳";
                    break;
                case "02":
                    res = "电子执法系统缴纳";
                    break;
                case "03":
                    res = "现场缴纳";
                    break;
            }
        }
        return res;
    }

    /**
     * 是否采取行政强制措施:如果有扣押的话 就是有采取强制措施   强制措施内容就是02
     *
     * @param withholdTypeCode 扣押方式编码
     * @param withholdType     扣押方式
     * @return Integer 1-是 0-否
     */
    public static Integer getIfEnforcementMeasure(String withholdTypeCode, String withholdType) {
        if (withholdTypeCode != null && withholdTypeCode != "") {
            if ("00".equals(withholdTypeCode) || "02".equals(withholdTypeCode) || "03".equals(withholdTypeCode)) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    /**
     * 是否采取行政强制措施：如果有扣押的话 就是有采取强制措施   强制措施内容就是02
     *
     * @param withholdTypeCode 扣押方式编码
     * @param withholdType     扣押方式
     * @return String
     */
    public static String getEnforcementMeasure(String withholdTypeCode, String withholdType) {
        if (withholdTypeCode != null && withholdTypeCode != "") {
            if ("00".equals(withholdTypeCode) || "02".equals(withholdTypeCode) || "03".equals(withholdTypeCode)) {
                return "拍卖或者依法处理查封、扣押的场所、设施或者财物";
            } else {
                return "0";
            }
        } else {
            return "";
        }
    }

    /**
     * 案件是否采取强制执行
     *
     * @param withholdTypeCode 扣押方式编码
     * @param withholdType     扣押方式
     * @return String 1-是 0-否
     */
    public static String getIfCompulsor(String withholdTypeCode, String withholdType) {
        if (withholdTypeCode != null && withholdTypeCode != "") {
            if ("00".equals(withholdTypeCode) || "01".equals(withholdTypeCode) || "02".equals(withholdTypeCode) || "03".equals(withholdTypeCode)) {
                return "1";
            } else {
                return "0";
            }
        } else {
            return "0";
        }
    }

    /**
     * 案件强制执行类型:我只把扣押先登和查封类型的给加到编码里   其他对应不上的我就加到kyfs里吧  编码里就不加了
     *
     * @param withholdTypeCode 扣押方式编码
     * @param withholdType     扣押方式
     * @return 加处罚款或者滞纳金    01	代履行	04
     * 拍卖或者依法处理查封、扣押的场所、设施或者财物	02	申请法院强制执行	05
     * 排除妨碍、恢复原状	03	法律规定的其他强制执行方式	06
     */
    public static String getCompulsoryType(String withholdTypeCode, String withholdType) {
        String res = "";
        //        先登 00
//        暂扣	01
//        扣押	02
//        查封	03
        if (withholdTypeCode != null && withholdTypeCode != "") {
            if ("00".equals(withholdTypeCode)) {
                res = "02";
            } else if ("01".equals(withholdTypeCode)) {
                res = "06";
            } else if ("02".equals(withholdTypeCode)) {
                res = "02";
            } else if ("03".equals(withholdTypeCode)) {
                res = "02";
            }
        }
        return res;
    }

    /**
     * 不予行政处罚的情形
     *
     * @param noPunishment         不予行政处罚的情形
     * @param decisionOfPunishment 处罚决定类型
     * @return 初次违法且危害后果轻微并及时改正，不予行政处罚	21
     * 违法行为轻微并及时改正，没有造成危害后果，不予行政处罚	22
     * 当事人有证据足以证明没有主观过错，不予行政处罚	23
     * 在不能控制自己行为时有违法行为，不予行政处罚，责令其监护人严加看管和治疗	24
     * 不满十四周岁的未成年人有违法行为，不予行政处罚，责令监护人加以管教	25
     * 违法事实不成立，不予行政处罚	26
     */
    public static String getNoPunishment(String decisionOfPunishment, String noPunishment) {
//        未发现涉嫌违法行为对应的行为人 NO_PUT_RECORD_WFHS
//        无法核实涉嫌违法行为人的基本信息 NO_PUT_RECORD_WFX
//        当事人未满十四周岁 NO_PUT_RECORD_WGD
//        当事人为精神病人或者智力残疾人，且在不能辨认或者不能控制自己行为时有违法行为 NO_PUT_RECORD_CCGX
//        未发现法律法规规章禁止的行为或者事实 NO_PUT_RECORD_CGQX
//        经责令改正，当事人已改正涉嫌违法行为，不存在应受行政处罚的行为或者事实 NO_PUT_RECORD_WXWSS
//        尚无法律法规规章的相关规定可以给予行政处罚 NO_PUT_RECORD_WCFXW
//        本案应当给予当事人罚款的行为处罚。经调查，对当事人的同一个违法行为已给予过罚款的行政处罚 NO_PUT_RECORD_YJCF
//        本案超越管辖权限 NO_PUT_RECORD_CGXQX
//        涉嫌违法行为已超过追究时效 NO_PUT_RECORD_CGSX
//        其他情形 NO_PUT_RECORD_QT
        if ("20".equals(decisionOfPunishment) && noPunishment != null && noPunishment != "") {
            switch (noPunishment) {
                case "NO_PUT_RECORD_WFHS":
                    return "26";
                case "NO_PUT_RECORD_WFX":
                    return "26";
                case "NO_PUT_RECORD_WGD":
                    return "25";
                case "NO_PUT_RECORD_CCGX":
                    return "24";
                case "NO_PUT_RECORD_CGQX":
                    return "26";
                case "NO_PUT_RECORD_WXWSS":
                    return "22";
                case "NO_PUT_RECORD_WCFXW":
                    return "26";
                case "NO_PUT_RECORD_YJCF":
                    return "26";
                case "NO_PUT_RECORD_CGXQX":
                    return "26";
                case "NO_PUT_RECORD_CGSX":
                    return "26";
                case "NO_PUT_RECORD_QT":
                    return "26";
                default:
                    return "26";
            }
        } else {
            return "";
        }
    }

    /**
     * 不予行政处罚的情形
     *
     * @param decisionOfPunishment 处罚决定类型
     * @param cqhczyj              案件处理审批表的，用于区分不予处罚的分类
     * @param cbryj                承办人意见，在上面那个分类没数据时
     * @return 初次违法且危害后果轻微并及时改正，不予行政处罚	21
     * 违法行为轻微并及时改正，没有造成危害后果，不予行政处罚	22
     * 当事人有证据足以证明没有主观过错，不予行政处罚	23
     * 在不能控制自己行为时有违法行为，不予行政处罚，责令其监护人严加看管和治疗	24
     * 不满十四周岁的未成年人有违法行为，不予行政处罚，责令监护人加以管教	25
     * 违法事实不成立，不予行政处罚	26
     */
    public static String getNoPunishmentNew(String decisionOfPunishment, String cqhczyj, String cbryj) {
        String res = StrUtil.EMPTY;
        if ("20".equals(decisionOfPunishment) && (!StrUtil.isEmptyIfStr(cqhczyj) || !StrUtil.isEmptyIfStr(cbryj))) {
            if (!StrUtil.isEmptyIfStr(cqhczyj)) {
                if (cqhczyj.contains("初次违法且危害后果轻微并及时改正")) {
                    res = "21";
                } else if (cqhczyj.contains("违法行为轻微并及时改正，没有造成危害后果")) {
                    res = "22";
                } else if (cqhczyj.contains("当事人有证据足以证明没有主观过错")) {
                    res = "23";
                }
            } else if (!StrUtil.isEmptyIfStr(cbryj)) {
                if (cbryj.contains("初次违法且危害后果轻微并及时改正")) {
                    res = "21";
                } else if (cbryj.contains("违法行为轻微并及时改正，没有造成危害后果")) {
                    res = "22";
                } else if (cbryj.contains("当事人有证据足以证明没有主观过错")) {
                    res = "23";
                }
            }
        }
        return res;
    }

    /**
     * 涉案交通工具信息-车牌颜色
     *
     * @param ys 颜色
     * @return String 蓝色,黄色,黄绿,渐变绿,黑色,白色,农绿,农黄,其他
     */
    public static String getPlateColor(String ys) {
        String res = "其他";
        if (!StrUtil.isEmptyIfStr(ys)) {
            if (ys.contains("白")) {
                res = "白色";
            } else if (ys.contains("蓝")) {
                res = "蓝色";
            } else if (ys.contains("农黄")) {
                res = "农黄";
            } else if (ys.contains("农绿")) {
                res = "农绿";
            } else if (ys.contains("黑")) {
                res = "黑色";
            } else if (ys.contains("黄绿")) {
                res = "黄绿";
            } else if (ys.contains("黄")) {
                res = "黄色";
            } else if (ys.contains("渐变绿")) {
                res = "渐变绿";
            }
        }
        return res;
    }

    /**
     * 根据中文的区获取6位所属区县级的
     * 行政区划
     *
     * @param ssqy 所属区域
     * @return String
     */
    public static String transRegionCode(String ssqy) {
        String res = "110000";
        if (!StrUtil.isEmptyIfStr(ssqy)) {
            switch (ssqy) {
                case "东城区":
                    res = "110101";
                    break;
                case "西城区":
                    res = "110102";
                    break;
                case "崇文区":
                    res = "110103";
                    break;
                case "宣武区":
                    res = "110104";
                    break;
                case "朝阳区":
                case "首都机场":
                    res = "110105";
                    break;
                case "丰台区":
                case "北京西站":
                    res = "110106";
                    break;
                case "石景山区":
                    res = "110107";
                    break;
                case "海淀区":
                    res = "110108";
                    break;
                case "门头沟区":
                    res = "110109";
                    break;
                case "房山区":
                    res = "110111";
                    break;
                case "通州区":
                    res = "110112";
                    break;
                case "顺义区":
                    res = "110113";
                    break;
                case "昌平区":
                    res = "110114";
                    break;
                case "大兴区":
                case "大兴机场":
                case "亦庄开发区":
                    res = "110115";
                    break;
                case "怀柔区":
                    res = "110116";
                    break;
                case "平谷区":
                    res = "110117";
                    break;
                case "密云县":
                case "密云区":
                    res = "110228";
                    break;
                case "延庆县":
                case "延庆区":
                    res = "110229";
                    break;
            }
        }
        return res;
    }
}
