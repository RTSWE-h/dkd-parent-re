package com.dkd.domain.vo;

import com.dkd.domain.Channel;
import com.dkd.domain.Sku;
import lombok.Data;

@Data
public class ChannelVo extends Channel {

    //货道商品信息
    private Sku sku;

}
