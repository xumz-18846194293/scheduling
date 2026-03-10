package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * CaseInfoVo
 *
 * @author shiwei
 * @version 1.0
 * @description 案件查询基本信息
 * @date 2023/2/21 19:53
 */
@Data
public class CaseJtbInfoCommonDC0002Vo {
    // 案件ID
    private String caseNum;
    // 案件编号
    private String bdbh;
    // 违法行为编码
    private String illegalActivitiesCode;
    // 违法行为
    private String illegalActivities;
    // 检查开始时间
    private Date checkStartTime;
    // 检查地点
    private String address;
    // 当事人类型编码
    private String partyTypeCode;

    // 检查地点纬度
    private String jcddjwzbwd;
    // 检查地点经度
    private String jcddjwzbjd;
    // 违章事由
    private String wzsy;
    // 执法人员1姓名
    private String enforcePeople1Name;
    // 执法人员2姓名
    private String enforcePeople2Name;
    // 执法人员1执法证号
    private String enforcePeople1Code;
    // 执法人员2执法证号
    private String enforcePeople2Code;
    // 行业类别编码
    private String industryTypeCode;
    // 行业板块编码
    private String industryCode;
    // 当事人名称
    private String dsrmc;
    // 统一社会信用代码
    private String tyshxydm;
    // 法定代表人
    private String fddbr;
    // 单位地址
    private String dwdz;
    // 住所
    private String zs;
    // 当事人证件号码
    private String dsrzjhm;
    // 当事人联系电话
    private String dsrlxdh;
    // 车辆牌号
    private String clph;
    // 执法机构代码
    private String orgId;
    // 执法机构名称
    private String orgName;
    // 案由
    private String caseReason;
    // 立案日期
    private Date registerTime;
    // 立案依据
    private String layj;
    // 案件来源
    private String caseSource;
    // 车主名称
    private String czmc;
    // 准驾证号
    private String zjzh;
    // 车辆运输证证件号
    private String clyszjh;
    // 车辆类型-车型
    private String cx;
    // 扣押方式编码 compulsoryType
    private String withholdTypeCode;
    // 扣押方式
    private String withholdType;
    // 车牌颜色
    private String plateColor;
    // 船舶识别号
    private String identificationNo;
    // 船舶识别号
    private String shipName;
    // 船舶MMSI码
    private String mmsino;
    // 车辆总重
    private Double carWeight;
    // 超限吨数
    private Double overWeight;
    // 车辆长
    private Double carLen;
    // 车辆宽
    private Double carWidth;
    // 车辆高
    private Double carHeight;
    // 所属区域
    private String ssqy;
    // 执法领域 根据行业判断
    private String lawArea;
}
