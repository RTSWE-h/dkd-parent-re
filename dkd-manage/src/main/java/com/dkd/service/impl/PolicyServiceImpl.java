package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Policy;
import com.dkd.service.PolicyService;
import com.dkd.mapper.PolicyMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_policy(策略表)】的数据库操作Service实现
* @createDate 2025-11-27 14:55:54
*/
@Service
public class PolicyServiceImpl extends ServiceImpl<PolicyMapper, Policy>
    implements PolicyService{

    /**
     * 查询策略列表
     * @param policy
     * @return
     */
    @Override
    public List<Policy> selectPolicyList(Policy policy) {
        return getBaseMapper().selectPolicyList(policy);
    }

    /**
     * 根据id查看详情
     * @param policyId
     * @return
     */
    @Override
    public Policy selectPolicyById(Long policyId) {
        return getBaseMapper().selectPolicyById(policyId);
    }

    /**
     * 新增策略
     * @param policy
     * @return
     */
    @Override
    public int insertPolicy(Policy policy) {
        return getBaseMapper().insertPolicy(policy);
    }

    /**
     * 修改策略
     * @param policy
     * @return
     */
    @Override
    public int updatePolicy(Policy policy) {
        return getBaseMapper().updatePolicy(policy);
    }

    /**
     * 删除策略
     * @param policyIds
     * @return
     */
    @Override
    public int deletePolicyByIds(Long[] policyIds) {
        return getBaseMapper().deletePolicyByIds(policyIds);
    }
}




