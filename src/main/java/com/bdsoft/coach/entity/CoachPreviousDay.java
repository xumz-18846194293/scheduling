package com.bdsoft.coach.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 长途大巴-前一天到岗客流
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("COACH_PREVIOUS_DAY")
public class CoachPreviousDay implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 文件ID
     */
    @TableId("FILEID")
    private String fileid;

    /**
     * 数据时间
     */
    @TableField("DATATIME")
    private String datatime;

    /**
     * 进京客运量（万人）
     */
    @TableField("ENTRY_PEOPLE_VOL")
    private String entryPeopleVol;

    /**
     * 出京客运量（万人）
     */
    @TableField("EXIT_PEOPLE_VOL")
    private String exitPeopleVol;

    /**
     * 总客运量（万人）
     */
    @TableField("ALL_PEOPLE_VOL")
    private String allPeopleVol;

    /**
     * 进京车次
     */
    @TableField("ENTRY_VEH_NUM")
    private String entryVehNum;

    /**
     * 出京车次
     */
    @TableField("EXIT_VEH_NUM")
    private String exitVehNum;

    /**
     * 总车次
     */
    @TableField("ALL_VEH_NUM")
    private String allVehNum;

    @TableField("UPDATER")
    private String updater;

    /**
     * 数据类型
     */
    @TableField("DATATYPE")
    private String datatype;

    /**
     * 客运站名称
     */
    @TableField("KYZNAME")
    private String kyzname;

    /**
     * 加车车次
     */
    @TableField("ADD_VEH_NUM")
    private String addVehNum;

    /**
     * 入库时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;


}
