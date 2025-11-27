package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Policy;
import com.dkd.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 策略控制器
 */
@RestController
@RequestMapping("/manage/policy")
public class PolicyController extends BaseController {

    @Autowired
    private PolicyService policyService;

    /**
     * 查询策略列表
     */
    @PreAuthorize("@ss.hasPermi('manage:policy:list')")
    @GetMapping("/list")
    public TableDataInfo list(Policy policy) {
        startPage();
        List<Policy> list = policyService.selectPolicyList(policy);
        return getDataTable(list);
    }

    /**
     * 根据id查看详情
     */
    @PreAuthorize("@ss.hasPermi('manage:policy:query')")
    @GetMapping(value = "/{policyId}")
    public AjaxResult getInfo(@PathVariable Long policyId) {
        return success(policyService.selectPolicyById(policyId));
    }

    /**
     * 新增策略
     */
    @PreAuthorize("@ss.hasPermi('manage:policy:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Policy policy) {
        return toAjax(policyService.insertPolicy(policy));
    }

    /**
     * 修改策略
     */
    @PreAuthorize("@ss.hasPermi('manage:policy:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Policy policy) {
        return toAjax(policyService.updatePolicy(policy));
    }

    /**
     * 删除策略
     */
    @PreAuthorize("@ss.hasPermi('manage:policy:remove')")
    @DeleteMapping("/{policyIds}")
    public AjaxResult remove(@PathVariable Long[] policyIds) {
        return toAjax(policyService.deletePolicyByIds(policyIds));
    }
}
