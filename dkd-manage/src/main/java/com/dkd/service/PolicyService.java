package com.dkd.service;

import com.dkd.domain.Policy;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_policy(策略表)】的数据库操作Service
* @createDate 2025-11-27 14:55:54
*/
public interface PolicyService extends IService<Policy> {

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
