package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.IdUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.bdsoft.dataTransformation.punish.entity.*;
import com.bdsoft.dataTransformation.punish.mapper.SAuRoleUserMapper;
import com.bdsoft.dataTransformation.punish.mapper.ZfryJbxxMapper;
import com.bdsoft.dataTransformation.punish.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import net.sourceforge.pinyin4j.PinyinHelper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 执法人员信息表 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Service
@DS("slave_6")
public class ZfryJbxxServiceImpl extends ServiceImpl<ZfryJbxxMapper, ZfryJbxx> implements IZfryJbxxService {

    @Resource
    private ZfryJbxxMapper zfryJbxxMapper;

    @Resource
    private IZfryJgxxService zfryJgxxService;

    @Resource
    private STreeNodeService sTreeNodeService;

    @Resource
    private ISAuUserService isAuUserService;

    @Resource
    private SAuRoleUserService sAuRoleUserService;

    @Override
    public List<Map> getZfryJbxxData() {
        return zfryJbxxMapper.getZfryJbxxData();
    }

    @Override
    public List<Map> getTest() {
       return zfryJbxxMapper.getTest();
    }

    /**
     * 同步人员数据到分析研判系统
     * @return 同步成功数量
     */
    @Override
    public Integer syncZfryDataToFxyp() {
        // 查询所有的人员信息
        List<ZfryJbxx> zfryJbxxList = this.list();
        Map<String, List<ZfryJbxx>> zfryJbxxListMap = zfryJbxxList.stream().collect(Collectors.groupingBy(ZfryJbxx::getYhm));
        // 查询所有的分析研判人员信息
        List<SAuUser> sAuUserList = isAuUserService.list();
        Map<String, List<SAuUser>> sAuUserListMap = sAuUserList.stream().collect(Collectors.groupingBy(SAuUser::getUserName));
        List<SAuUser> tempSAuUserList = null;
        List<ZfryJbxx> withOutJbxxList = new ArrayList<>();
        for(String yhm : zfryJbxxListMap.keySet()) {
            tempSAuUserList = sAuUserListMap.get(yhm);
            if(tempSAuUserList == null || sAuUserListMap.size() == 0) {
                withOutJbxxList.addAll(zfryJbxxListMap.get(yhm));
            }
            tempSAuUserList = null;
        }
        System.out.println("SAuUser表中没有的人员信息数量：" + withOutJbxxList.size());
        System.out.println("SAuUser表中没有的人员信息：" + withOutJbxxList);
        List<SAuUser> userList = new ArrayList<>();
        SAuUser user;
        for(ZfryJbxx zfryJbxx : withOutJbxxList) {
            user = new SAuUser();
            user.setId(UUID.randomUUID().toString());
            user.setUserName(zfryJbxx.getYhm());
            //默认密码Jtw@123456
            user.setPassWord("M2IZmht2uQmmiA2+DMBKnd1GlQXSreDZ4Ly7WeE9svB9azGX4SmDdFXYsKAJZ0jy10+ErMbBEJIbWGX5L5KNn53aoNTuaqf5FHUARD1t4eQIizb3iSLLvPkY9CKwFnD8ZwBDKS72GmoHGOT7mOCnPV4BvycuMc7uzTPVEOmsKRg=");
            user.setDescription(zfryJbxx.getZwxm());
            user.setIsRelevance(1);
            user.setIsEnabled("1");
            user.setNodeId(zfryJbxx.getSsjgid().toString());
            user.setIsAdmin("0");
            user.setIsRead("1");
            user.setIsLocked("0");
            user.setSecretLevel(0);
            user.setDataruleA01(0L);
            user.setBinarydataruleA01("000000000000000000000000000000000000000000000000000000000000000");
            user.setDeleteflag(0);
            user.setCreateTime(new Date());
            user.setUpdateTime(new Date());
            user.setUserType(0);
            user.setIsBuiltIn(0);
            user.setCertifictetypeid("1");
            user.setCertifictenumber(zfryJbxx.getYhm());
            userList.add(user);
        }
        System.out.println(userList);
        isAuUserService.saveBatch(userList);
        return userList.size();
    }

    /**
     * 同步机构数据到分析研判系统
     * @return 同步成功数量
     */
    @Override
    public Integer syncJgxxDataToFxyp() {
        //查询所有的机构信息
        List<ZfryJgxx> zfryJgxxList = zfryJgxxService.list();
        Map<Integer, List<ZfryJgxx>> jgxxListMap = zfryJgxxList.stream().collect(Collectors.groupingBy(ZfryJgxx::getId));
        //查询所有的分析研判机构信息
        List<STreeNode> sTreeNodeList = sTreeNodeService.list();
        Map<String, List<STreeNode>> sTreeNodeListMap = sTreeNodeList.stream().collect(Collectors.groupingBy(STreeNode::getNodeId));
        List<STreeNode> tempNodeList = null;
        //STreeNode表中没有的机构信息
        List<ZfryJgxx> resultJgxxList = new ArrayList<>();
        for(Integer jgxxId : jgxxListMap.keySet()) {
            tempNodeList = sTreeNodeListMap.get(String.valueOf(jgxxId));
            if(tempNodeList == null || tempNodeList.size() == 0) {
                resultJgxxList.addAll(jgxxListMap.get(jgxxId));
            }
            tempNodeList = null;
        }
        System.out.println("STreeNode表中没有的机构信息数量：" + resultJgxxList.size());
        System.out.println("STreeNode表中没有的机构信息：" + resultJgxxList);
        List<STreeNode> nodeList = new ArrayList<>();
        List<STreeNode> nodeListTemp;
        STreeNode node;
        for(ZfryJgxx zfryJgxx : resultJgxxList) {
            node = new STreeNode();
            node.setNodeId(String.valueOf(zfryJgxx.getId()));
            node.setNodeName(zfryJgxx.getOrgName());
            node.setNodeCode(ToHanyuPinYin(zfryJgxx.getOrgName()));
            node.setNodeShort(zfryJgxx.getOrgName());
            node.setParentId(zfryJgxx.getParentId());
            node.setPorder(1);
            node.setIsUsed(0);
            node.setLevelValue(zfryJgxx.getOrganizationLevel());
            node.setUnit(String.valueOf(zfryJgxx.getId()));
            node.setNodeType("A");
            node.setPrivateClound(0);
            node.setMaxgroupnum(63);
            node.setCreateTime(new Date());
            node.setAdmindivisioncode(String.valueOf(zfryJgxx.getId()));
            nodeListTemp = sTreeNodeListMap.get(node.getParentId());
            if(nodeListTemp == null) {
                for(STreeNode nodeTemp : nodeList) {
                    if(nodeTemp.getNodeId().equals(node.getParentId())) {
                        node.setTreePath(nodeTemp.getTreePath() + zfryJgxx.getId() + "/");
                        nodeList.add(node);
                        break;
                    }
                }
            } else {
                node.setTreePath(nodeListTemp.get(0).getTreePath() + zfryJgxx.getId() + "/");
                nodeList.add(node);
            }
            nodeListTemp = null;
        }
        System.out.println(nodeList.size());
        nodeList.stream().map(STreeNode::getTreePath).forEach(System.out::println);
        if(nodeList != null && nodeList.size() != 0) {
            sTreeNodeService.saveBatch(nodeList);
        }
        return resultJgxxList.size();
    }

    /**
     * 同步人员数据角色信息
     * @return 同步成功数量
     */
    @Override
    public Integer syncZfryRoleData(String nodeId, String roleId) {
        //查询当前机构
        STreeNode sTreeNode = sTreeNodeService.getById(nodeId);
        LambdaQueryWrapper<STreeNode> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.likeRight(STreeNode::getTreePath, sTreeNode.getTreePath());
        //查询出当前机构下的所有机构
        List<STreeNode> sTreeNodeList = sTreeNodeService.list(lambdaQueryWrapper);
        //当前机构下的所有机构ID集合
        List<String> nodeIdList = sTreeNodeList.stream().map(STreeNode::getNodeId).collect(Collectors.toList());
        LambdaQueryWrapper<SAuUser> sAuUserLambdaQueryWrapper = Wrappers.lambdaQuery();
        sAuUserLambdaQueryWrapper.in(SAuUser::getNodeId, nodeIdList);
        //查询机构下的所有用户
        List<SAuUser> sAuUserList = isAuUserService.list(sAuUserLambdaQueryWrapper);
        SAuRoleUser sAuRoleUser;
        List<SAuRoleUser> sAuRoleUserList = new ArrayList<>();
        for(SAuUser sAuUser : sAuUserList) {
            sAuRoleUser = new SAuRoleUser();
            sAuRoleUser.setUserId(sAuUser.getId());
            sAuRoleUser.setNodeId(sAuUser.getNodeId());
            sAuRoleUser.setRoleId(roleId);
            sAuRoleUser.setId(IdUtil.fastUUID());
            sAuRoleUser.setCreateTime(new Date());
            sAuRoleUser.setDeleteFlag(0);
            sAuRoleUser.setUpdateTime(new Date());
            sAuRoleUserList.add(sAuRoleUser);
        }
        System.out.println(sAuRoleUserList);
        sAuRoleUserService.saveBatch(sAuRoleUserList);
        return sAuRoleUserList.size();
    }


    public static String ToHanyuPinYin(String chineseStr) {
        StringBuilder pinyin = new StringBuilder();
        for (int i = 0; i < chineseStr.length(); i++) {
            char c = chineseStr.charAt(i);
            String[] pinyinArr = PinyinHelper.toHanyuPinyinStringArray(c);
            if (pinyinArr != null && pinyinArr.length > 0) {
                pinyin.append(pinyinArr[0].charAt(0));
            } else {
                pinyin.append(c);
            }
        }
        return pinyin.toString();
    }


    public static void main(String[] args) {
        System.out.println(UUID.randomUUID());
    }
}
