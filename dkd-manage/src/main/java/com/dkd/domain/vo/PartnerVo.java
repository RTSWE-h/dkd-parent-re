package com.dkd.domain.vo;

import com.dkd.domain.Partner;
import lombok.Data;

@Data
public class PartnerVo extends Partner {
    /**
     * 点位数量
     */
    private Integer nodeCount;

}
