package com.bdsoft.laxxGpsZh.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonBasic;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法行为_立案信息 Mapper 接口
 * </p>
 *
 * @author 徐明志
 * @since 2022-10-02
 */
public interface ZfxwLaxxMapper extends BaseMapper<ZfxwLaxx> {

    List<Map> selectGxsjsjCase(String jckssj);

    List<Map> selectGxsjsjCaseErro(String jckssj,String erroMsg);

    List<Map> pushGxsjsjCaseByCaseId(String dddh, String jckssj);
}
