package com.dkd.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class ChannelDto {

    private String innerCode;

    private List<ChannelSkuDto> channelList;
}
