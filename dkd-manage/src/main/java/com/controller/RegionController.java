package com.controller;

import com.dkd.common.core.domain.AjaxResult;
import com.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("manage/region")
public class RegionController {
    @Autowired
    RegionService regionService;

    @PreAuthorize("@ss.hasPermi('manage:region:list')")
    @GetMapping("/list")
    public AjaxResult list(){
        return AjaxResult.success(regionService.list());
    }
}
