package com.dkd.controller;

import com.dkd.common.annotation.Log;
import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.common.enums.BusinessType;
import com.dkd.common.utils.poi.ExcelUtil;
import com.dkd.domain.Node;
import com.dkd.domain.vo.NodeVo;
import com.dkd.service.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("manage/node")
public class NodeController extends BaseController {
    @Autowired
    private NodeService nodeService;

    /**
     * 查询节点列表
     * @param node 查询条件
     * @return 节点列表数据
     */
    @PreAuthorize("@ss.hasPermi('manage:node:list')")
    @GetMapping("/list")
    public TableDataInfo list(Node node){
        startPage();
        List<NodeVo> voList = nodeService.selectNodeVoList(node);
        return getDataTable(voList);
    }

    /**
     * 导出点位管理列表
     */
    @PreAuthorize("@ss.hasPermi('manage:node:export')")
    @Log(title = "点位管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Node node)
    {
        List<Node> list = nodeService.selectNodeList(node);
        ExcelUtil<Node> util = new ExcelUtil<Node>(Node.class);
        util.exportExcel(response, list, "点位管理数据");
    }

    /**
     * 获取节点详情
     * @param id 节点ID
     * @return 节点详情
     */
    @PreAuthorize("@ss.hasPermi('manage:vm:list')") // 修正权限注解
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Integer id) {
        return success(nodeService.selectNodeById(id));
    }

    /**
     * 新增节点
     * @param node 节点信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:node:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Node node) {
        return toAjax(nodeService.insertNode(node));
    }

    /**
     * 修改节点
     * @param node 节点信息
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:node:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Node node) {
        return toAjax(nodeService.updateNode(node));
    }

    /**
     * 删除节点
     * @param ids 节点ID
     * @return 操作结果
     */
    @PreAuthorize("@ss.hasPermi('manage:node:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids) {
        return toAjax(nodeService.deleteNodeByIds(ids));
    }
}
