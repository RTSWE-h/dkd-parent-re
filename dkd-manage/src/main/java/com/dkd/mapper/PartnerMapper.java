package com.dkd.mapper;

import com.dkd.domain.Partner;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dkd.domain.vo.PartnerVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_partner(合作商表)】的数据库操作Mapper
* @createDate 2025-11-18 16:27:59
* @Entity com.dkd.domain.Partner
*/
public interface PartnerMapper extends BaseMapper<Partner> {

    List<Partner> selectPartnerList(Partner partner);

    List<PartnerVo> selectPartnerVoList(Partner partner);

    int insertPartner(Partner partner);

    int updatePartner(Partner partner);
}




