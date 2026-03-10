package com.bdsoft.bigScreenExtract.fzjd.enums;

import java.math.BigDecimal;

/**
 * 法治监督年指标表标准参数枚举类.
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName DpFzjdNzbbEnums.java
 * @createTime 2022年05月31日 11:46:00
 */
public enum DpFzjdNzbbEnums {
    ALZFGWBZY("A类执法岗位标准一", BigDecimal.valueOf(60)),
    ALZFGWBZE("A类执法岗位标准二", BigDecimal.valueOf(70)),
    ALZFGWBZS("A类执法岗位标准三", BigDecimal.valueOf(90)),
    AGRYBZY("A岗人员标准一", BigDecimal.valueOf(60)),
    AGRYBZE("A岗人员标准二", BigDecimal.valueOf(90)),
    AGRJBZY("A岗人均标准一", BigDecimal.valueOf(80)),
    AGRJBZE("A岗人均标准二", BigDecimal.valueOf(90)),
    ZFZGKSBZY("执法资格考试标准一", BigDecimal.valueOf(60)),
    ZFZGKSBZE("执法资格考试标准二", BigDecimal.valueOf(70)),
    ZFZGKSBZS("执法资格考试标准三", BigDecimal.valueOf(90)),
    ZFKSZFZDBZY("执法考试执法总队标准一", BigDecimal.valueOf(60)),
    ZFKSZFZDBZE("执法考试执法总队标准二", BigDecimal.valueOf(90)),
    ZFKSJTYSBBZY("执法考试交通运输部标准一", BigDecimal.valueOf(60)),
    ZFKSJTYSBBZE("执法考试交通运输部标准二", BigDecimal.valueOf(90)),
    ZFKSSZFBZY("执法考试市政府标准一", BigDecimal.valueOf(60)),
    ZFKSSZFBZE("执法考试市政府标准二", BigDecimal.valueOf(90)),
    ZFKSSJTWBZY("执法考试市交通委标准一", BigDecimal.valueOf(60)),
    ZFKSSJTWBZE("执法考试市交通委标准二", BigDecimal.valueOf(90)),
    WFXWBZY("违法行为标准一", BigDecimal.valueOf(60)),
    WFXWBZE("违法行为标准二", BigDecimal.valueOf(70)),
    WFXWBZS("违法行为标准三", BigDecimal.valueOf(90)),
    SXYSBZY("涉刑移送标准一", BigDecimal.valueOf(90)),
    AJPCZFZDBZY("案卷评查执法总队标准一", BigDecimal.valueOf(60)),
    AJPCZFZDBZE("案卷评查执法总队标准二", BigDecimal.valueOf(90)),
    AJPCJTYSBBZY("案卷评查交通运输部标准一", BigDecimal.valueOf(60)),
    AJPCJTYSBBZE("案卷评查交通运输部标准二", BigDecimal.valueOf(90)),
    AJPCSZFBZY("案卷评查市政府标准一", BigDecimal.valueOf(60)),
    AJPCSZFBZE("案卷评查市政府标准二", BigDecimal.valueOf(90)),
    AJPCSJTWBZY("案卷评查市交通委标准一", BigDecimal.valueOf(60)),
    AJPCSJTWBZE("案卷评查市交通委标准二", BigDecimal.valueOf(90));

    private String name;

    private BigDecimal value;

    DpFzjdNzbbEnums(String name, BigDecimal value){
        this.name = name;
        this.value = value;
    }

    public BigDecimal getValue(){
        return this.value;
    }
}
