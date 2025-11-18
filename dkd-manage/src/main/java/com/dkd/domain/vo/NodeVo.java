package com.dkd.domain.vo;

import com.dkd.domain.Node;
import com.dkd.domain.Partner;
import com.dkd.domain.Region;
import lombok.Data;

@Data
public class NodeVo extends Node {

    /**
     * 区域名称
     */
    private Region regionName;
    /**
     * 合作商名称
     */
    private Partner partnerName;

}
