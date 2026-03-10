package com.bdsoft.perdept.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author Zhao
 * @create 2021-12-07-19:11
 */
@Data
public class PeopleInfo {

    private Integer id;//用户ID

    private String username;//用户名
    private String nickname;//昵称
    private String phone;//手机号
    private String password;//密码
    private Long sysOrgId;//所属执法机构部门id
    private Long sysPostId;//职务岗位ID
    private Integer status;
    private String iconUrl;
    private String lawNumber;
    private Integer type;
    private Integer postLevel;
    private String hireTurn;
    private String chineseName;
    private String sex;
    private String idcard;
    private String idcardFront;
    private String idcardBack;
    private String idcardValidity;
    private String birthday;
    private String marriage;
    private String nation;
    private String politiclawCategory;
    private String lawCategory;
    private String joinPartDate;
    private String joinWorkDate;
    private String joinLawDate;
    private String workAge;
    private Integer veteran;
    private String professionalTitle;
    private String beforeCompany;
    private String beforePost;
    private String beforeInsuranceMonth;
    private String household;
    private String householdPlace;
    private String nativePlace;
    private String archiveNo;
    private String highestDegree;
    private String organization;
    private String lawArea;
    private String interest;
    private String telephone;
    private String email;
    private String wechat;
    private String homeAddress;
    private String salaryCard;
    private String callNoheight;
    private String height;
    private String weight;
    private String uniformSize;
    private String shoesSize;
    private String joinDate;
    private String formalDate;
    private String stopDate;
    private String leaveDate;
    private String expireDate;
    private String retireDate;
    private String personStatus;
    private String reviewStatus;
    private String signUrl;
    private String reviewBy;
    private String reviewTime;
    private String createBy;
    private String createTime;
    private String updateTime;

}
