package com.bdsoft.dataTransformation.punish.controller;


import com.bdsoft.dataTransformation.punish.service.IZfryJbxxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法人员信息表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@RestController
@RequestMapping("/zfryJbxx")
public class ZfryJbxxController {

    @Autowired
    private IZfryJbxxService iZfryJbxxService;
    @RequestMapping("getZfryJbxxData")
    public List<Map> getZfryJbxxData(){
        return iZfryJbxxService.getZfryJbxxData();
    }
    @RequestMapping("test")
    public List<Map> getTest(){
        return iZfryJbxxService.getTest();
    }

    /**
     * 同步人员数据到分析研判系统
     * @return 同步成功数量
     */
    @RequestMapping("syncZfryDataToFxyp")
    public Integer syncZfryDataToFxyp(){
        return iZfryJbxxService.syncZfryDataToFxyp();
    }

    /**
     * 同步机构数据到分析研判系统
     * @return 同步成功数量
     */
    @RequestMapping("syncJgxxDataToFxyp")
    public Integer syncJgxxDataToFxyp(){
        return iZfryJbxxService.syncJgxxDataToFxyp();
    }

    /**
     * 同步人员数据角色信息
     * @return 同步成功数量
     */
    @RequestMapping("syncZfryRoleData")
    public Integer syncZfryRoleData(String nodeId, String roleId){
        return iZfryJbxxService.syncZfryRoleData(nodeId, roleId);
    }
}
