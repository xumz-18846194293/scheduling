/**
 * @projectName scheduling
 * @package com.bdsoft.caseShare.caseEnum
 * @className com.bdsoft.caseShare.caseEnum.CflbEnum
 */
package com.bdsoft.caseShare.caseEnum;

/**
 * CflbEnum
 * @description 处罚案件-处罚类别枚举类
 * @author shiwei
 * @date 2023/3/16 9:51
 * @version 1.0
 */
public enum CflbEnum {
    JG("警告"),
    FK("罚款"),
    MS("没收违法所得、没收非法财物"),
    MSWFSD("没收违法所得"),
    MSFFCW("没收非法财物"),
    ZLTCTY("责令停产停业"),
    ZKDXXKZZZ("暂扣或者吊销许可证、暂扣或者吊销执照"),
    ZKDXXKZ("暂扣或者吊销许可证"),
    ZFDXZZ("暂扣或者吊销执照"),
    XZJL("行政拘留"),
    TBPP("通报批评"),
    ZKXKZJ("暂扣许可证件"),
    DXXKZJ("吊销许可证件"),
    JDZZDJ("降低资质等级"),
    XZKZSCJYHD("限制开展生产经营活动"),
    ZLGB("责令关闭"),
    XZCY("限制从业");

    /**
     * 处罚类别
    **/
    private String cflb;

    CflbEnum(String cflb){
        this.cflb = cflb;
    }

    public String getCflb() {
        return cflb;
    }
}