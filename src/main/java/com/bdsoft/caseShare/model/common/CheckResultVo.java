package com.bdsoft.caseShare.model.common;

/**
 * 校验通用vo
 * @author pc
 */
public class CheckResultVo {
    /**
     * 校验ID
     */
    private String caseId;

    /**
     * 数据来源，2网约车处罚系统 1.老处罚系统 3.协同办案系统
     */
    private Integer caseSource;

    /**
     * 校验结果
     */
    private Boolean checkFlg;

    /**
     * 校验说明
     */
    private String checkMsg;

    public Boolean getCheckFlg() {
        return checkFlg;
    }

    public void setCheckFlg(Boolean checkFlg) {
        this.checkFlg = checkFlg;
    }

    public String getCheckMsg() {
        return checkMsg;
    }

    public void setCheckMsg(String checkMsg) {
        this.checkMsg = checkMsg;
    }

    public CheckResultVo(Boolean checkFlg, String checkMsg) {
        this.checkFlg = checkFlg;
        this.checkMsg = checkMsg;
    }

    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }

    public Integer getCaseSource() {
        return caseSource;
    }

    public void setCaseSource(Integer caseSource) {
        this.caseSource = caseSource;
    }
}
