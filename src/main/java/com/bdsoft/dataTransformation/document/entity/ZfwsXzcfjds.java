package com.bdsoft.dataTransformation.document.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_XZCFJDS")
public class ZfwsXzcfjds implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("DSR")
    private String dsr;

    @TableField("XB")
    private String xb;

    @TableField("NL")
    private String nl;

    @TableField("ZY")
    private String zy;

    @TableField("SFZH")
    private String sfzh;

    @TableField("CPH")
    private String cph;

    @TableField("CX")
    private String cx;

    @TableField("DLYSZ")
    private String dlysz;

    @TableField("YYZ")
    private String yyz;

    @TableField("LSZYZ")
    private String lszyz;

    @TableField("DW")
    private String dw;

    @TableField("LXDH")
    private String lxdh;

    @TableField("DZ")
    private String dz;

    @TableField("WFSSJZJ")
    private String wfssjzj;

    /**
     * 执法依据
     */
    @TableField("ZFYJ")
    private String zfyj;

    @TableField("AJLY")
    private String ajly;

    /**
     * 执法依据条
     */
    @TableField("ZFYJT")
    private String zfyjt;

    /**
     * 执法依据款
     */
    @TableField("ZFYJK")
    private String zfyjk;

    /**
     * 执法依据项
     */
    @TableField("ZFYJX")
    private String zfyjx;

    /**
     * 处罚依据款
     */
    @TableField("CFYJK")
    private String cfyjk;

    /**
     * 处罚依据项
     */
    @TableField("CFYJX")
    private String cfyjx;

    @TableField("CFJG")
    private String cfjg;

    @TableField("CFJE")
    private String cfje;

    @TableField("FYBMMC")
    private String fybmmc;

    @TableField("QSRQZ")
    private String qsrqz;

    @TableField("QSRQ")
    private String qsrq;

    @TableField("DOC_USE_ID")
    private String docUseId;

    @TableField("DOC_CODE")
    private String docCode;

    @TableField("DOC_NO")
    private String docNo;

    @TableField("BEGIN_TIME")
    private Date beginTime;

    @TableField("FINISH_TIME")
    private Date finishTime;

    @TableField("DOC_CONTENT")
    private String docContent;

    @TableField("SEND_TYPE")
    private String sendType;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("XGSJ")
    private String xgsj;

    @TableField("CJRY")
    private String cjry;

    @TableField("XGRJ")
    private String xgrj;

    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 处罚依据
     */
    @TableField("CFYJ")
    private String cfyj;

    /**
     * 处罚依据条
     */
    @TableField("CFYJT")
    private String cfyjt;

    /**
     * 处罚依据ID
     */
    @TableField("CFYJ_CODE")
    private String cfyjCode;

    /**
     * 违法依据ID
     */
    @TableField("WFYJ_CODE")
    private String wfyjCode;


}
