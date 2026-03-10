package com.bdsoft.caseShare.utils;

import cn.hutool.core.util.StrUtil;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;
import com.bdsoft.caseShare.model.common.CheckResultVo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * @author pc
 * 委里案件信息数据校验
 */
public class CaseWlCheckutil {
    public static String NEED_TO_CHECK = "id,cfXdrMc,cfXdrShxym,cfFrdb,cfXdrLb,cfXdrZjlx,"
            + "cfXdrZjhm,cfWsh,cfWfxw,cfYj,cfNr,cfJdrq,cfCfjg,sysCode,sysName";

    /**
     * 校验-双公示案件
     **/
    public static CheckResultVo checkWl(TPenaltyTemplate one) throws Exception {
        Field[] fields = one.getClass().getDeclaredFields();
        Boolean checkFlg = true;
        String checkMsg = "";
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK.contains(fieldName)) {
                    Object obj = getFieldCheckByName(fieldName, new CaseWlCheckutil(), one);
                    if (obj != null) {
                        CheckResultVo vo = (CheckResultVo) obj;
                        if (!vo.getCheckFlg()) {
                            // 有字段校验不通过就停止
                            checkFlg = vo.getCheckFlg();
                            checkMsg = vo.getCheckMsg();
                            break;
                        }
                    } else {
                        throw new Exception("转换CheckResultVo失败");
                    }
                }
            }
            return new CheckResultVo(checkFlg, checkMsg);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e);
        }
    }

    /**
     * 校验-ID也就是案件ID
     * 要求：不得为空
     **/
    public static CheckResultVo checkId(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-行政相对人名称
     * 要求：不得为空、test 等词或包含 null，且长度必须大于一个汉字或大于三个字符
     **/
    public static CheckResultVo checkCfXdrMc(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfXdrMc())) {
            return NOOK(fieldName, "为空");
        } else if (one.getCfXdrMc().toLowerCase().contains("test")) {
            return NOOK(fieldName, "含有test");
        } else if (one.getCfXdrMc().toLowerCase().contains("null")) {
            return NOOK(fieldName, "含有null");
        } else if (one.getCfXdrMc().toLowerCase().contains("测试")) {
            return NOOK(fieldName, "含有测试");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-行政相对人类别及相关字段
     * 要求：按照字典表校验。字典表值范围：法人及非法人组织、自然人、个体工商
     **/
    public static CheckResultVo checkCfXdrLb(TPenaltyTemplate one, String fieldName) {
        if (!StrUtil.isEmptyIfStr(one.getCfXdrLb())) {
            switch (one.getCfXdrLb()) {
                case "法人及非法人组织":
                case "个体工商户":
                case "自然人":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getCfXdrLb());
            }
        } else {
            return NOOK(fieldName, "为空");
        }
    }

    /**
     * 校验-行政相对人代码_1(统一社会信用代码) todo
     * 要求：1．“行政相对人类别”为法人及非法人组织
     * 时，此项必填。
     * 2．“行政相对人类别”为自然人时，此项必
     * 须为空。
     * 3．“行政相对人类别”为个体工商户时，此
     * 项必填，并按统一社会信用代码规则校验或填
     * 17 个 0+X。
     **/
    public static CheckResultVo checkCfXdrShxym(TPenaltyTemplate one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrShxym())) {
                    return NOOK(fieldName, "为空");
                } else if (one.getCfXdrShxym().length() < 18) {
                    return NOOK(fieldName, "不合规范，统一社会信用代码长度不应该小于18");
                } else {
                    return OK(fieldName);
                }
            } else if ("个体工商户".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrShxym())) {
                    return NOOK(fieldName, "为空");
                } else if (one.getCfXdrShxym().length() < 18) {
                    return NOOK(fieldName, "不合规范，统一社会信用代码长度不应该小于18");
                } else if (!"00000000000000000X".equals(one.getCfXdrShxym())) {
//                    return NOOK(fieldName, "不合规范，个体工商的统一社会信用代码应为17个0+X");
                    return OK(fieldName);
                } else {
                    return OK(fieldName);
                }
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrShxym())) {
                    return OK(fieldName);
                } else {
                    return NOOK(fieldName, "不为空");
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法定代表人
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项必填，且不得包含*或 null
     * 或 test，且长度必须大于一个汉字或大于三个
     * 字符。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空。
     */
    public static CheckResultVo checkCfFrdb(TPenaltyTemplate one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb()) || "个体工商户".equals(one.getCfXdrLb())) {
                if (StrUtil.isEmptyIfStr(one.getCfFrdb())) {
                    return NOOK(fieldName, "为空");
                } else if (one.getCfFrdb().toLowerCase().contains("test")) {
                    return NOOK(fieldName, "含有test");
                } else if (one.getCfFrdb().toLowerCase().contains("null")) {
                    return NOOK(fieldName, "含有null");
                } else if (one.getCfFrdb().toLowerCase().contains("测试")) {
                    return NOOK(fieldName, "含有测试");
                } else if (one.getCfFrdb().toLowerCase().contains("*")) {
                    return NOOK(fieldName, "含有*");
                } else {
                    return OK(fieldName);
                }
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfFrdb())) {
                    return OK(fieldName);
                } else {
                    return NOOK(fieldName, "不为空");
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-证件类型
     * 要求：1．“行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项必须为空。
     * 2. “行政相对人类别”为自然人时，此项必填，
     * 按照字典表校验或以“其他-”开头。字典表值
     * 范围：
     *  身份证
     *  护照号
     *  港澳居民来往内地通行证
     *  台湾居民来往大陆通行证
     *  外国人永久居留身份证
     */
    public static CheckResultVo checkCfXdrZjlx(TPenaltyTemplate one, String fieldName) {
        if ("自然人".equals(one.getCfXdrLb())) {
            if (StrUtil.isBlankIfStr(one.getCfXdrZjlx())) {
                return NOOK(fieldName, "为空");
            } else {
                switch (one.getCfXdrZjlx()) {
                    case "身份证":
                    case "护照号":
                    case "港澳居民来往内地通行证":
                    case "台湾居民来往大陆通行证":
                    case "外国人永久居留身份证":
                        return OK(fieldName);
                    default:
                        return NOOK(fieldName, "不是指定字典表值：" + one.getCfXdrZjlx());
                }
            }
        } else if ("法人及非法人组织".equals(one.getCfXdrLb()) || "个体工商户".equals(one.getCfXdrLb())) {
            if (StrUtil.isBlankIfStr(one.getCfXdrZjlx())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不为空");
            }
        }
        return checkCfXdrLb(one, "cfXdrLb");
    }

    /**
     * 校验-证件号码
     * 要求：1. “证件类型”为空时，此项必须为空；“证
     * 件类型”不为空时，此项必填。
     * 2. “证件类型”为“身份证”时，按照身份证
     * 号规则校验。
     */
    public static CheckResultVo checkCfXdrZjhm(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfXdrZjlx())) {
            if (StrUtil.isEmptyIfStr(one.getCfXdrZjhm())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不为空");
            }
        } else {
            if (StrUtil.isEmptyIfStr(one.getCfXdrZjhm())) {
                return NOOK(fieldName, "为空");
            } else {
                // todo身份证号
                return OK(fieldName);
            }
        }
    }

    /**
     * 校验-行政处罚决定书文号
     * 要求：1. 必填。
     * 2. 不得包含*或 null 或 test。
     * 3. 文书号中包含“简”字且第一个字不为“简”
     * 字的被认为是简易处罚，简易处罚都会作为不
     * 合规数据打回，并且不得上报。
     * 4. 文书号中含有两个“当”字的会作为简易处
     * 罚的疑问数据进入确认库，需上报单位进行核
     * 实确认。
     * 5. 文书号中含有一个“当”字的且处罚机关名
     * 称中不包含“当阳”、“当涂”、“当雄”、
     * “当湖”的会作为简易处罚的疑问数据进入确
     * 认库，需上报单位进行核实确认。
     * 6. 文书号中含有“不罚”或“不予”会作为不
     * 予处罚的疑问数据进入确认库，需上报单位进
     * 行核实确认。
     */
    public static CheckResultVo checkCfWsh(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfWsh())) {
            return NOOK(fieldName, "为空");
        } else if (one.getCfWsh().toLowerCase().contains("test")) {
            return NOOK(fieldName, "含有test");
        } else if (one.getCfWsh().toLowerCase().contains("null")) {
            return NOOK(fieldName, "含有null");
        } else if (one.getCfWsh().toLowerCase().contains("测试")) {
            return NOOK(fieldName, "含有测试");
        } else if (one.getCfWsh().toLowerCase().contains("*")) {
            return NOOK(fieldName, "含有*");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-违法行为类型
     * 要求：1. 必填。
     * 2. 若包含符合身份证号编码规则的连续字符，
     * 将作为疑问数据进入确认库，需上报单位进行
     * 核实确认
     */
    public static CheckResultVo checkCfWfxw(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfWfxw())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚依据
     * 要求：1. 必填。
     * 2. 若包含符合身份证号编码规则的连续字符，
     * 将作为疑问数据进入确认库，需上报单位进行
     * 核实确认
     */
    public static CheckResultVo checkCfYj(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfYj())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚内容
     * 要求：1. 必填。
     * 2. 若包含符合身份证号编码规则的连续字符，
     * 将作为疑问数据进入确认库，需上报单位进行
     * 核实确认
     */
    public static CheckResultVo checkCfNr(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfNr())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚决定日期
     * 要求：必填
     */
    public static CheckResultVo checkCfJdrq(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfJdrq())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚机关
     * 要求：必填
     */
    public static CheckResultVo checkCfCfjg(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfCfjg())) {
            return NOOK(fieldName, "为空");
        } else {
            if ("北京市交通委员会".equals(one.getCfCfjg())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "为" + one.getCfCfjg());
            }
        }
    }

    /**
     * 校验-案件的系统来源编码
     * 要求：必填
     */
    public static CheckResultVo checkSysCode(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSysCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-案件的系统来源名称
     * 要求：必填
     */
    public static CheckResultVo checkSysName(TPenaltyTemplate one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSysName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByName(String fieldName, Object o, TPenaltyTemplate one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 校验通过
     *
     * @param fieldName 校验的属性名
     **/
    public static CheckResultVo OK(String fieldName) {
        return new CheckResultVo(true, "校验" + fieldName + "通过");
    }

    /**
     * 校验不通过
     *
     * @param fieldName 校验的属性名
     * @param msg       校验不通过原因
     **/
    public static CheckResultVo NOOK(String fieldName, String msg) {
        return new CheckResultVo(false, "校验" + fieldName + "不通过，" + msg);
    }
}
