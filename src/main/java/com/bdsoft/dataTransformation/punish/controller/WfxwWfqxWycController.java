package com.bdsoft.dataTransformation.punish.controller;


import com.bdsoft.dataTransformation.punish.service.IWfxwWfqxWycService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 违法行为违法情形表-网约车系统 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@RestController
@RequestMapping("/wfxwWfqxWyc")
public class WfxwWfqxWycController {

    @Autowired
    private IWfxwWfqxWycService iWfxwWfqxWycService;

    @RequestMapping("getWfxwWfqxWyc")
    public List<Map> getWfxwWfqxWyc(){
        return iWfxwWfqxWycService.getWfxwWfqxWyc();
    }
}
