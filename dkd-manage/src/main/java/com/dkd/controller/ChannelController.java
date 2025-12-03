package com.dkd.controller;

import com.dkd.common.core.controller.BaseController;
import com.dkd.common.core.domain.AjaxResult;
import com.dkd.common.core.page.TableDataInfo;
import com.dkd.domain.Channel;
import com.dkd.domain.dto.ChannelDto;
import com.dkd.service.ChannelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manage/channel")
public class ChannelController extends BaseController {
    @Autowired
    private ChannelService channelService;

    /**
     * 查询频道列表
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:list')")
    @GetMapping("/list")
    public TableDataInfo list(Channel channel) {
        // 实现分页查询逻辑
        startPage();
        List<Channel> list = channelService.selectChannelList(channel);
        return getDataTable(list);
    }

    /**
     * 根据ID查询频道详情
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:query')")
    @GetMapping(value = "/id")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(channelService.selectChannelById(id));
    }

    /**
     * 根据InnerCode查询频道详情
     * @param innerCode
     * @return
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:query')")
    @GetMapping(value = "/list/{innerCode}")
    public AjaxResult getInfoInnerCode(@PathVariable String innerCode) {
        return success(channelService.selectChannelByInnerCode(innerCode));
    }

    /**
     * 新增频道
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Channel channel) {
        return toAjax(channelService.insertChannel(channel));
    }

    /**
     * 修改频道
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Channel channel) {
        return toAjax(channelService.updateChannel(channel));
    }

    /**
     * 删除频道
     */
    @PreAuthorize("@ss.hasPermi('manage:channel:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(channelService.deleteChannelByIds(ids));
    }

    @PutMapping("/config")
    public AjaxResult config(@RequestBody ChannelDto channelDto) {
        return toAjax(channelService.updateChannelBatch(channelDto));
    }
}
