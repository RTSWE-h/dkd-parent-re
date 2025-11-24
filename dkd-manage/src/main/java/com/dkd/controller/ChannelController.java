package com.dkd.controller;

import com.dkd.common.core.page.TableDataInfo;
import com.dkd.service.ChannelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/manage/channel")
public class ChannelController {
    @Autowired
    private ChannelService channelService;


}
