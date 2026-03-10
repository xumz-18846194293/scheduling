package com.bdsoft.coach.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 长途大巴-前一天到岗客流
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
public class CoachPreviousDayModel implements Serializable {


    /**
     * 文件ID
     */
    @Alias("FILEID")
    private String fileid;

    /**
     * 数据时间
     */
    @Alias("DATATIME")
    private String datatime;

    /**
     * 进京客运量（万人）
     */
    @Alias("ENTRY_PEOPLE_VOL")
    private String entryPeopleVol;

    /**
     * 出京客运量（万人）
     */
    @Alias("EXIT_PEOPLE_VOL")
    private String exitPeopleVol;

    /**
     * 总客运量（万人）
     */
    @Alias("ALL_PEOPLE_VOL")
    private String allPeopleVol;

    /**
     * 进京车次
     */
    @Alias("ENTRY_VEH_NUM")
    private String entryVehNum;

    /**
     * 出京车次
     */
    @Alias("EXIT_VEH_NUM")
    private String exitVehNum;

    /**
     * 总车次
     */
    @Alias("ALL_VEH_NUM")
    private String allVehNum;

    @Alias("UPDATER")
    private String updater;

    /**
     * 数据类型
     */
    @Alias("DATATYPE")
    private String datatype;

    /**
     * 客运站名称
     */
    @Alias("KYZNAME")
    private String kyzname;

    /**
     * 加车车次
     */
    @Alias("ADD_VEH_NUM")
    private String addVehNum;

    /**
     * 入库时间
     */
    @Alias("CREATE_DATE")
    private Date createDate;


}
