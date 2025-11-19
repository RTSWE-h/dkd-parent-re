package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Partner;
import com.dkd.domain.vo.PartnerVo;
import com.dkd.service.PartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manage/partner")
public class PartnerController extends BaseController {
    @Autowired
    PartnerService partnerService;

    @PreAuthorize("@ss.hasPermi('manage:partner:list')")
    @GetMapping("/list")
    public TableDataInfo list(Partner partner){
        startPage();
        List<PartnerVo> voList = partnerService.selectPartnerVoList(partner);
        return getDataTable(voList);
    }

    @PostMapping
    @PreAuthorize("@ss.hasPermi('manage:partner:add')")
    public AjaxResult add(@RequestBody Partner partner){
        return toAjax(partnerService.insertPartner(partner));
    }

    @PutMapping
    public AjaxResult update(@RequestBody Partner partner){
        return toAjax(partnerService.updatePartner(partner));
    }

}
