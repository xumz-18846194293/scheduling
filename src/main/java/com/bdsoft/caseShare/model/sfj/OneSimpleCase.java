/**
 * @projectName scheduling
 * @package com.bdsoft.caseShare.model
 * @className com.bdsoft.caseShare.model.sfj.OneSimpleCase
 */
package com.bdsoft.caseShare.model.sfj;

import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.model.common.CheckResultVo;

import java.util.List;

/**
 * OneSimpleCase
 * @description 司法局-简易案件
 * @author shiwei
 * @date 2023/5/8 10:17
 * @version 1.0
 */
public class OneSimpleCase {
    private TblCaseSimpleBasic basic;
    private TblCaseSimplePower power;
    private List<TblCaseSimpleStaff> staff;
    /**
     * 校验情况：用于输出，不做库更新
    **/
    private CheckResultVo checkResultVo;

    public TblCaseSimpleBasic getBasic() {
        return basic;
    }

    public void setBasic(TblCaseSimpleBasic basic) {
        this.basic = basic;
    }

    public TblCaseSimplePower getPower() {
        return power;
    }

    public void setPower(TblCaseSimplePower power) {
        this.power = power;
    }

    public List<TblCaseSimpleStaff> getStaff() {
        return staff;
    }

    public void setStaff(List<TblCaseSimpleStaff> staff) {
        this.staff = staff;
    }

    public CheckResultVo getCheckResultVo() {
        return checkResultVo;
    }

    public void setCheckResultVo(CheckResultVo checkResultVo) {
        this.checkResultVo = checkResultVo;
    }
}
 