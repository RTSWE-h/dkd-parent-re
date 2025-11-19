package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Partner;
import com.dkd.domain.vo.PartnerVo;
import com.dkd.service.PartnerService;
import com.dkd.mapper.PartnerMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_partner(合作商表)】的数据库操作Service实现
* @createDate 2025-11-18 16:27:59
*/
@Service
public class PartnerServiceImpl extends ServiceImpl<PartnerMapper, Partner>
    implements PartnerService{

    @Override
    public List<Partner> selectPartnerList(Partner partner) {
        return getBaseMapper().selectPartnerList(partner);
    }

    @Override
    public List<PartnerVo> selectPartnerVoList(Partner partner) {
        return getBaseMapper().selectPartnerVoList(partner);
    }

    @Override
    public int insertPartner(Partner partner) {
        return getBaseMapper().insertPartner(partner);
    }

    @Override
    public int updatePartner(Partner partner) {
        return getBaseMapper().updatePartner(partner);
    }
}




