package com.bdsoft.caseShare.utils;

import cn.hutool.core.util.StrUtil;
import com.bdsoft.caseShare.caseEnum.CflbEnum;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.google.common.base.Joiner;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/**
 * @author pc
 * 双公示案件信息数据校验
 */
public class CaseSgsCheckutil {
    public static String NEED_TO_CHECK = "id,cfXdrMc,cfXdrLb,cfXdrShxym,cfXdrGszc,cfXdrZzjg," + "cfXdrSwdj," + "cfXdrSydw," + "cfXdrShzz," + "cfFrdb," + "cfFrZjlx," + "cfFrZjhm," + "cfXdrZjlx," + "cfXdrZjhm," + "cfWsh," + "cfWfxw," + "cfSy," + "cfYj," + "cfNr," + "cfCflb," + "cfNrFk," + "cfNrWfff," + "cfNrZkdx," + "cfJdrq," + "cfYxq," + "cfGsjzq," + "cfCfjg," + "cfCfjgdm," + "cfSjly," + "cfSjlydm," + "dataFlag," + "cfWfxwfl," + "cfCfgsqx," + "cfKsqsdgsq," + "cfJym";


    /**
     * 校验-双公示案件
     **/
    public static CheckResultVo checkSgs(TXyRecordsPunishSjtw one) throws Exception {
        Field[] fields = one.getClass().getDeclaredFields();
        Boolean checkFlg = true;
        String checkMsg = "";
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK.contains(fieldName)) {
                    Object obj = getFieldCheckByName(fieldName, new CaseSgsCheckutil(), one);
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
    public static CheckResultVo checkId(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfXdrMc(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfXdrLb(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfXdrShxym(TXyRecordsPunishSjtw one, String fieldName) {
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
     * 校验-行政相对人代码_2 (工商注册号) todo
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，依据“行政相对人代码_1(统一
     * 社会信用代码)”字段值判断：
     * （1）“行政相对人代码_1(统一社会信用代码)”
     * 为 17 个 0+X 时，此项必填。
     * （2）“行政相对人代码_1(统一社会信用代码)”
     * 为其他时，此项选填。
     * 2.“行政相对人类别”为自然人时，此项必须
     * 为空
     **/
    public static CheckResultVo checkCfXdrGszc(TXyRecordsPunishSjtw one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb()) || "个体工商户".equals(one.getCfXdrLb())) {
                if ("00000000000000000X".equals(one.getCfXdrShxym()) && StrUtil.isBlankIfStr(one.getCfXdrGszc())) {
                    return NOOK(fieldName, "为空，统一社会信用代码为17个0+X下工商注册号不能为空");
                } else {
                    return OK(fieldName);
                }
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrGszc())) {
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
     * 校验-行政相对人代码_3(组织机构代码)
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项选填。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空。
     **/
    public static CheckResultVo checkCfXdrZzjg(TXyRecordsPunishSjtw one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("个体工商户".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrZzjg())) {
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
     * 校验-行政相对人代码_4(税务登记号)
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项选填。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空
     **/
    public static CheckResultVo checkCfXdrSwdj(TXyRecordsPunishSjtw one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("个体工商户".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrSwdj())) {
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
     * 校验-行政相对人代码_5(事业单位证书号)
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项选填。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空
     **/
    public static CheckResultVo checkCfXdrSydw(TXyRecordsPunishSjtw one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("个体工商户".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrSydw())) {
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
     * 校验-行政相对人代码_6(社会组织登记证号)
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项选填。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空
     **/
    public static CheckResultVo checkCfXdrShzz(TXyRecordsPunishSjtw one, String fieldName) {
        // 处罚相对人类别校验通过下
        CheckResultVo vo = checkCfXdrLb(one, "cfXdrLb");
        if (vo.getCheckFlg()) {
            if ("法人及非法人组织".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("个体工商户".equals(one.getCfXdrLb())) {
                return OK(fieldName);
            } else if ("自然人".equals(one.getCfXdrLb())) {
                if (StrUtil.isBlankIfStr(one.getCfXdrShzz())) {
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
    public static CheckResultVo checkCfFrdb(TXyRecordsPunishSjtw one, String fieldName) {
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
                if (StrUtil.isBlankIfStr(one.getCfXdrShzz())) {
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
     * 校验-法定代表人证件类型
     * 要求：1. “行政相对人类别”为法人及非法人组织、
     * 个体工商户时，此项选填，填写后“法定代表
     * 人证件号码”必填。
     * 2. “行政相对人类别”为自然人时，此项必须
     * 为空。
     * 3. 按照字典表校验或以“其他-”开头。字典
     * 表值范围：
     *  身份证
     *  护照号
     *  港澳居民来往内地通行证
     *  台湾居民来往大陆通行证
     *  外国人永久居留身份证
     */
    public static CheckResultVo checkCfFrZjlx(TXyRecordsPunishSjtw one, String fieldName) {
        if ("法人及非法人组织".equals(one.getCfXdrLb()) || "个体工商户".equals(one.getCfXdrLb())) {
            return OK(fieldName);
        } else if ("自然人".equals(one.getCfXdrLb())) {
            if (StrUtil.isBlankIfStr(one.getCfFrZjlx())) {
                return OK(fieldName);
            } else {
                NOOK(fieldName, "不为空");
            }
        }
        return checkCfFrZjlx(one, "cfFrZjlx");
    }

    /**
     * 校验-法定代表人证件号码
     * 要求：1. “法定代表人证件类型”填写后，此项必填；
     * “法定代表人证件类型”为空时，此项必须为
     * 空。
     * 2．“法定代表人证件类型”为“身份证”时，
     * 按照身份证号规则校验
     */
    public static CheckResultVo checkCfFrZjhm(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfFrZjlx())) {
            if (StrUtil.isEmptyIfStr(one.getCfFrZjhm())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不为空");
            }
        } else {
            if (StrUtil.isEmptyIfStr(one.getCfFrZjhm())) {
                return NOOK(fieldName, "为空");
            } else {
                // todo身份证号
                return OK(fieldName);
            }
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
    public static CheckResultVo checkCfXdrZjlx(TXyRecordsPunishSjtw one, String fieldName) {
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
                        return NOOK(fieldName, "不是指定字典表值：" + one.getCfFrZjlx());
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
    public static CheckResultVo checkCfXdrZjhm(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfWsh(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfWfxw(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfWfxw())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-违法事实
     * 要求：1. 必填。
     * 2. 若包含符合身份证号编码规则的连续字符，
     * 将作为疑问数据进入确认库，需上报单位进行
     * 核实确认
     */
    public static CheckResultVo checkCfSy(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfSy())) {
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
    public static CheckResultVo checkCfYj(TXyRecordsPunishSjtw one, String fieldName) {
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
    public static CheckResultVo checkCfNr(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfNr())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚类别
     * 要求：1. 必填。
     * 2. 按照字典表校验或以“其他-”开头。包含
     * 多项时以分号（“;”）分隔。字典表值范围：
     *  警告
     *  罚款
     *  没收违法所得
     *  没收非法财物
     *  没收违法所得、没收非法财物
     *  责令停产停业
     *  暂扣或者吊销许可证
     *  暂扣或者吊销执照
     *  暂扣或者吊销许可证、暂扣或者吊销
     * 执照
     *  行政拘留
     *  通报批评
     *  暂扣许可证件
     *  吊销许可证件
     *  降低资质等级
     *  限制开展生产经营活动
     *  责令关闭
     *  限制从业
     */
    public static CheckResultVo checkCfCflb(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfCflb())) {
            return NOOK(fieldName, "为空");
        } else {
            String[] arr = one.getCfCflb().split(";");
            for (int i = 0; i < arr.length; i++) {
                switch (arr[i]) {
                    case "警告":
                    case "罚款":
                    case "没收违法所得":
                    case "没收非法财物":
                    case "没收违法所得、没收非法财物":
                    case "责令停产停业":
                    case "暂扣或者吊销许可证":
                    case "暂扣或者吊销执照":
                    case "暂扣或者吊销许可证、暂扣或者吊销执照":
                    case "行政拘留":
                    case "通报批评":
                    case "暂扣许可证件":
                    case "吊销许可证件":
                    case "降低资质等级":
                    case "限制开展生产经营活动":
                    case "责令关闭":
                    case "限制从业":
                        continue;
                    default:
                        return NOOK(fieldName, "不是指定字典表值：" + one.getCfCflb());
                }
            }
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚金额(万元)
     * 要求：1.“处罚类别”包含罚款时，此项必填，且数
     * 据必须大于 0。
     * 2. “处罚类别”为其他时，此项选填。
     * 3. 数字校验，精确到小数点后 6 位。
     * 4. 该字段数值大于等于 100 的作为疑问数据
     * 进入确认库，需上报单位进行核实确认。
     */
    public static CheckResultVo checkCfNrFk(TXyRecordsPunishSjtw one, String fieldName) {
        if (one.getCfCflb().contains("罚款")) {
            if (StrUtil.isEmptyIfStr(one.getCfNrFk())) {
                return NOOK(fieldName, "为空");
            } else {
                return OK(fieldName);
            }
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-没收违法所得、没收非法财物的金额（万元）
     * 要求：1. “处罚类别”包含没收违法所得、没收非法
     * 财物时，此项必填。
     * 2. “处罚类别”为其他时，此项选填。
     * 3. 数字校验，精确到小数点后 6 位。
     * 4. 该字段数值大于等于 100 的作为疑问数据
     * 进入确认库，需上报单位进行核实确认
     */
    public static CheckResultVo checkCfNrWfff(TXyRecordsPunishSjtw one, String fieldName) {
        if (one.getCfCflb().contains("没收违法所得") || one.getCfCflb().contains("没收非法财物")) {
            if (StrUtil.isEmptyIfStr(one.getCfNrWfff())) {
                return NOOK(fieldName, "为空");
            } else {
                return OK(fieldName);
            }
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-暂扣或吊销证照名称及编号
     * 要求：1. “处罚类别”包含暂扣或者吊销许可证、暂
     * 扣或者吊销执照时，此项必填。
     * 2．“处罚类别”为其他时，此项选填。
     */
    public static CheckResultVo checkCfNrZkdx(TXyRecordsPunishSjtw one, String fieldName) {
        if (one.getCfCflb().contains("暂扣或者吊销许可证") || one.getCfCflb().contains("暂扣或者吊销执照")) {
            if (StrUtil.isEmptyIfStr(one.getCfNrZkdx())) {
                return NOOK(fieldName, "为空");
            } else {
                return OK(fieldName);
            }
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚决定日期
     * 要求：必填
     */
    public static CheckResultVo checkCfJdrq(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfJdrq())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-处罚有效期
     * 要求：必填
     */
    public static CheckResultVo checkCfYxq(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfYxq())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-公示截止期
     * 要求：必填
     */
    public static CheckResultVo checkCfGsjzq(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfGsjzq())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }


    /**
     * 校验-处罚机关
     * 要求：必填
     */
    public static CheckResultVo checkCfCfjg(TXyRecordsPunishSjtw one, String fieldName) {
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
     * 校验-处罚机关统一社会信用代码
     * 要求：必填
     */
    public static CheckResultVo checkCfCfjgdm(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfCfjgdm())) {
            return NOOK(fieldName, "为空");
        } else {
            if ("11110000000021063W".equals(one.getCfCfjgdm())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "为" + one.getCfCfjgdm());
            }
        }
    }

    /**
     * 校验-数据来源单位
     * 要求：必填
     */
    public static CheckResultVo checkCfSjly(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfSjly())) {
            return NOOK(fieldName, "为空");
        } else {
            if ("北京市交通运输综合执法总队".equals(one.getCfSjly())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "为" + one.getCfSjly());
            }
        }
    }

    /**
     * 校验-数据来源单位统一社会信用代码
     * 要求：必填
     */
    public static CheckResultVo checkCfSjlydm(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfSjlydm())) {
            return NOOK(fieldName, "为空");
        } else {
            if ("11110000MB1D3102XX".equals(one.getCfSjlydm())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "为" + one.getCfSjlydm());
            }
        }
    }

    /**
     * 校验-主体类型:0：法人，1：自然人
     * 要求：必填
     */
    public static CheckResultVo checkDataFlag(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getDataFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-违法行为分类
     * 要求：必填
     */
    public static CheckResultVo checkCfWfxwfl(TXyRecordsPunishSjtw one, String fieldName) {
//        if (StrUtil.isEmptyIfStr(one.getCfWfxwfl())) {
//            return NOOK(fieldName, "为空");
//        } else {
////            if ("不纳入".equals(one.getCfWfxwfl())) {
////                return NOOK(fieldName, "为不纳入");
////            } else {
//                return OK(fieldName);
////            }
//        }
        return OK(fieldName);
    }

    /**
     * 校验-处罚公示期限
     * 要求：必填
     */
    public static CheckResultVo checkCfCfgsqx(TXyRecordsPunishSjtw one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCfCfgsqx())) {
            return NOOK(fieldName, "为空");
        } else if ("0".equals(one.getCfCfgsqx().trim())) {
            return NOOK(fieldName, "为0");
        } else {
            return OK(fieldName);
        }
    }

    /**CfCfgsqx
     * 校验-可申请缩短公示期
     * 要求：选填
     */
    public static CheckResultVo checkCfKsqsdgsq(TXyRecordsPunishSjtw one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-校验码
     * 要求：必填
     */
    public static CheckResultVo checkCfJym(TXyRecordsPunishSjtw one, String fieldName) {
//        if (StrUtil.isEmptyIfStr(one.getCfJym())) {
//            return NOOK(fieldName, "为空");
//        } else {
//            return OK(fieldName);
//        }
        // 2024-11-20去掉校验码的必填校验，pdf文档没这个数据项，一包也说这个不一定有，用户决定先去掉这个校验，观察一段时间
        return OK(fieldName);
    }

    /**
     * 根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByName(String fieldName, Object o, TXyRecordsPunishSjtw one) {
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

    /**
     * 转换-处罚类别
     * 要求：1. 必填。
     * 2. 按照字典表校验或以“其他-”开头。包含
     * 多项时以分号（“;”）分隔。字典表值范围：
     *  警告
     *  罚款
     *  没收违法所得
     *  没收非法财物
     *  没收违法所得、没收非法财物
     *  责令停产停业
     *  暂扣或者吊销许可证
     *  暂扣或者吊销执照
     *  暂扣或者吊销许可证、暂扣或者吊销
     * 执照
     *  行政拘留
     *  通报批评
     *  暂扣许可证件
     *  吊销许可证件
     *  降低资质等级
     *  限制开展生产经营活动
     *  责令关闭
     *  限制从业
     */
    public static TXyRecordsPunishSjtw transformCfCflb(TXyRecordsPunishSjtw one) {
        if (!StrUtil.isEmptyIfStr(one.getCfCflb())) {
            String cfCflb = one.getCfCflb();
            Set<String> lbSet = new HashSet<>();
            for (int i = 0; i < CflbEnum.values().length; i++) {
                if (cfCflb.contains(CflbEnum.values()[i].getCflb())) {
                    lbSet.add(CflbEnum.values()[i].getCflb());
                }
            }
            if (!lbSet.isEmpty()) {
                cfCflb = Joiner.on(";").join(lbSet);
            } else {
                // 属于处罚类别有值，但完全不包含指定类别的情况
                cfCflb = one.getCfCflb();
            }
            one.setCfCflb(cfCflb);
        }
        return one;
    }

    // 本地测试
    public static void main(String[] args) {
        TXyRecordsPunishSjtw bean = new TXyRecordsPunishSjtw();
        try {
            bean.setCfCflb("罚款,");
//            bean = transformCfCflb(bean);
//            CheckResultVo vo = checkSgs(bean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
