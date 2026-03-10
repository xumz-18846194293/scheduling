/**
 * @projectName scheduling
 * @package com.bdsoft.caseShare.model
 * @className com.bdsoft.caseShare.model.sfj.OneCommonCase
 */
package com.bdsoft.caseShare.model.sfj;

import com.bdsoft.caseShare.entity.sfj.*;
import com.bdsoft.caseShare.model.common.CheckResultVo;

import java.util.List;

/**
 * OneCommonCase
 * @description 司法局-一般案件
 * @author shiwei
 * @date 2023/5/8 10:17
 * @version 1.0
 */
public class OneCommonCase {
    private TblCaseCommonBasic basic;
    private TblCaseCommonPower power;
    private List<TblCaseCommonStaff> staff;
    private TblCaseCommonInspection inspection;
    private TblCaseCommonComplain complain;
    private TblCaseCommonReport report;
    private TblCaseCommonElse elseOne;
    private TblCaseCommonAssign assign;
    private TblCaseCommonMediaExposure mediaExposure;
    private TblCaseCommonParallel parallel;
    private TblCaseCommonSuperior superior;
    /**
     * 校验情况：用于输出，不做库更新
    **/
    private CheckResultVo checkResultVo;

    public TblCaseCommonBasic getBasic() {
        return basic;
    }

    public void setBasic(TblCaseCommonBasic basic) {
        this.basic = basic;
    }

    public TblCaseCommonPower getPower() {
        return power;
    }

    public void setPower(TblCaseCommonPower power) {
        this.power = power;
    }

    public List<TblCaseCommonStaff> getStaff() {
        return staff;
    }

    public void setStaff(List<TblCaseCommonStaff> staff) {
        this.staff = staff;
    }

    public TblCaseCommonInspection getInspection() {
        return inspection;
    }

    public void setInspection(TblCaseCommonInspection inspection) {
        this.inspection = inspection;
    }

    public TblCaseCommonComplain getComplain() {
        return complain;
    }

    public void setComplain(TblCaseCommonComplain complain) {
        this.complain = complain;
    }

    public TblCaseCommonReport getReport() {
        return report;
    }

    public void setReport(TblCaseCommonReport report) {
        this.report = report;
    }

    public TblCaseCommonElse getElseOne() {
        return elseOne;
    }

    public void setElseOne(TblCaseCommonElse elseOne) {
        this.elseOne = elseOne;
    }

    public TblCaseCommonAssign getAssign() {
        return assign;
    }

    public void setAssign(TblCaseCommonAssign assign) {
        this.assign = assign;
    }

    public TblCaseCommonMediaExposure getMediaExposure() {
        return mediaExposure;
    }

    public void setMediaExposure(TblCaseCommonMediaExposure mediaExposure) {
        this.mediaExposure = mediaExposure;
    }

    public TblCaseCommonParallel getParallel() {
        return parallel;
    }

    public void setParallel(TblCaseCommonParallel parallel) {
        this.parallel = parallel;
    }

    public TblCaseCommonSuperior getSuperior() {
        return superior;
    }

    public void setSuperior(TblCaseCommonSuperior superior) {
        this.superior = superior;
    }

    public CheckResultVo getCheckResultVo() {
        return checkResultVo;
    }

    public void setCheckResultVo(CheckResultVo checkResultVo) {
        this.checkResultVo = checkResultVo;
    }
}
 