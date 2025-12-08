package com.dkd.domain.dto;

import lombok.Data;

@Data
public class TaskDetailsDto {
    private String channelCode;
    private Integer expectCapacity;
    private Long skuId;
    private String skuName;
    private String skuImage;

}
