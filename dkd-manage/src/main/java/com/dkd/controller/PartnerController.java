package com.dkd.controller;

import cn.hutool.http.HttpResponse;
import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.common.utils.SecurityUtils;
import com.dkd.common.utils.poi.ExcelUtil;
import com.dkd.domain.Partner;
import com.dkd.domain.vo.PartnerVo;
import com.dkd.service.PartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("manage/partner")
public class PartnerController extends BaseController {
    @Autowired
    PartnerService partnerService;

    /**
     * 获取列表
     * @param partner
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:list')")
    @GetMapping("/list")
    public TableDataInfo list(Partner partner){
        startPage();
        List<PartnerVo> voList = partnerService.selectPartnerVoList(partner);
        return getDataTable(voList);
    }

    /**
     * 导出数据
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, Partner partner) {
        List<Partner> list = partnerService.selectPartnerList(partner);
        ExcelUtil<Partner> util = new ExcelUtil<Partner>(Partner.class);
        util.exportExcel(response, list, "合作商数据");
    }

    /**
     * 获取详情
     * @param id
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Integer id){
        return success(partnerService.selectPartnerById(id));
    }

    /**
     * 添加
     * @param partner
     * @return
     */
    @PostMapping
    @PreAuthorize("@ss.hasPermi('manage:partner:add')")
    public AjaxResult add(@RequestBody Partner partner){
        return toAjax(partnerService.insertPartner(partner));
    }

    /**
     * 修改
     * @param partner
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:edit')")
    @PutMapping
    public AjaxResult update(@RequestBody Partner partner){
        return toAjax(partnerService.updatePartner(partner));
    }

    /**
     * 删除
     * @param ids
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids){
        return toAjax(partnerService.deletePartnerByIds(ids));
    }

    /**
     * 重置合作商密码
     * @param id
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:partner:resetPwd')")
    @PutMapping("/resetPwd/{id}")
    public AjaxResult resetPwd(@PathVariable Integer id){
        Partner partner = new Partner();
        partner.setId(id);
        partner.setPassword(SecurityUtils.encryptPassword("123456"));
        return toAjax(partnerService.updatePartner(partner));
    }

}
