package com.dkd.mapper;

import com.dkd.domain.Policy;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_policy(策略表)】的数据库操作Mapper
* @createDate 2025-11-27 14:55:54
* @Entity com.dkd.domain.Policy
*/
public interface PolicyMapper extends BaseMapper<Policy> {

    /**
     * 查询策略列表
     * @param policy
     * @return
     */
    List<Policy> selectPolicyList(Policy policy);

    /**
     * 根据id查询详情
     * @param policyId
     * @return
     */
    Policy selectPolicyById(Long policyId);

    /**
     * 新增策略
     * @param policy
     * @return
     */
    int insertPolicy(Policy policy);

    /**
     * 修改策略
     * @param policy
     * @return
     */
    int updatePolicy(Policy policy);

    /**
     * 删除策略
     * @param policyIds
     * @return
     */
    int deletePolicyByIds(Long[] policyIds);
}




