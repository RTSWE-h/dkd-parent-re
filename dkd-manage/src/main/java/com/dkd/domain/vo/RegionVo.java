package com.dkd.domain.vo;

import com.dkd.domain.Region;
import lombok.Data;

@Data
public class RegionVo extends Region {
    /**
     * 点位数量
     */
    private Integer nodeCount;
}
