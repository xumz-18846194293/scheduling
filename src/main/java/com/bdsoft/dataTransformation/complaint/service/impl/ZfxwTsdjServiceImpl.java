package com.bdsoft.dataTransformation.complaint.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.addressTranslation.entity.JhptTsjb8;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.bdsoft.dataTransformation.complaint.mapper.ZfxwTsdjMapper;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjService;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author Administrator
* @description 针对表【ZFXW_TSDJ(执法行为_投诉登记)】的数据库操作Service实现
* @createDate 2022-11-28 19:27:51
*/
@Service
@DS("slave_1")
public class ZfxwTsdjServiceImpl extends ServiceImpl<ZfxwTsdjMapper, ZfxwTsdj>
    implements ZfxwTsdjService{

    @Resource
    private ZfxwTsdjMapper zfxwTsdjMapper;

    @Override
    public void deleteAndSaveData(List<ZfxwTsdj> tsdjList) {
        //工单号集合
        List<String> gdhList = tsdjList.stream().map(ZfxwTsdj::getGdh).collect(Collectors.toList());
        List<String> djcllshList = tsdjList.stream().map(ZfxwTsdj::getDjcllsh).collect(Collectors.toList());
        if (gdhList.size() > 0) {
            if(gdhList.size() < 1000) {
                removeByGdh(gdhList);
            } else {
                //按1000分组删除
                List<List<String>> partition = Lists.partition(gdhList, 1000);
                for(List<String> part : partition){
                    removeByGdh(part);
                }
            }
        }
        if (djcllshList.size() > 0) {
            if(djcllshList.size() < 1000) {
                removeByDjcllsh(djcllshList);
            } else {
                //按1000分组删除
                List<List<String>> partition = Lists.partition(djcllshList, 1000);
                for(List<String> part : partition){
                    removeByDjcllsh(part);
                }
            }
        }
        //再插入数据
        this.saveBatch(tsdjList);
    }

    private void removeByGdh(List<String> gdhList){
        LambdaQueryWrapper<ZfxwTsdj> deleteWrapper = Wrappers.lambdaQuery();
        deleteWrapper.in(ZfxwTsdj::getGdh, gdhList);
        //删除已存在的数据
        this.remove(deleteWrapper);
    }

    @Override
    public void deleteAndSaveDataOld(List<ZfxwTsdj> zfxwTsdjList) {
        //流水号集合
        List<String> djcllshList = zfxwTsdjList.stream().map(ZfxwTsdj::getDjcllsh).collect(Collectors.toList());
        if (djcllshList.size() > 0) {
            if(djcllshList.size() < 1000) {
                removeByDjcllsh(djcllshList);
            } else {
                //按1000分组删除
                List<List<String>> partition = Lists.partition(djcllshList, 1000);
                for(List<String> part : partition){
                    removeByDjcllsh(part);
                }
            }
        }
        //再插入数据
        this.saveBatch(zfxwTsdjList);
    }

    @Override
    public List<JhptTsjb8> getZfxwTsdj() {
        return zfxwTsdjMapper.getZfxwTsdj();
    }

    private void removeByDjcllsh(List<String> djcllshList){
        LambdaQueryWrapper<ZfxwTsdj> wrapper = Wrappers.lambdaQuery();
        wrapper.in(ZfxwTsdj::getDjcllsh, djcllshList);
        //删除已存在的数据
        this.remove(wrapper);
    }
}




