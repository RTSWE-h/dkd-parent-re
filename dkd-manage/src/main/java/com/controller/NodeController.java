package com.controller;

import com.dkd.common.core.domain.AjaxResult;
import com.service.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("manage/node")
public class NodeController {
    @Autowired
    NodeService nodeService;

    @PreAuthorize("@ss.hasPermi('manage:node:list')")
    @GetMapping("/list")
    public AjaxResult list(){
        return AjaxResult.success(nodeService.list());
    }
}
