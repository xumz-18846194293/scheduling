package com.bdsoft.caseShare.model.jtb;

/**
 * 交通部校验通用vo
 * @author pc
 */
public class CheckJtbVo {
    /**
     * 校验ID
     */
    private String caseId;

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

    public CheckJtbVo(Boolean checkFlg, String checkMsg) {
        this.checkFlg = checkFlg;
        this.checkMsg = checkMsg;
    }

    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }
}
