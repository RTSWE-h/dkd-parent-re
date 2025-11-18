package com.dkd.service;

import com.dkd.domain.Partner;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dkd.domain.vo.PartnerVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_partner(合作商表)】的数据库操作Service
* @createDate 2025-11-18 16:27:59
*/
public interface PartnerService extends IService<Partner> {

    List<Partner> selectPartnerList(Partner partner);

    List<PartnerVo> selectPartnerVoList(Partner partner);
}
