package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.utils.SecurityUtils;
import com.dkd.common.utils.StringUtils;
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

    /**
     * 查询合作商列表
     * @param partner
     * @return
     */
    @Override
    public List<Partner> selectPartnerList(Partner partner) {
        return getBaseMapper().selectPartnerList(partner);
    }

    /**
     * 查询合作商列表
     * @param partner
     * @return
     */
    @Override
    public List<PartnerVo> selectPartnerVoList(Partner partner) {
        return getBaseMapper().selectPartnerVoList(partner);
    }

    /**
     * 添加合作商
     * @param partner
     * @return
     */
    @Override
    public int insertPartner(Partner partner) {
        partner.setPassword(SecurityUtils.encryptPassword(partner.getPassword()));
        return getBaseMapper().insertPartner(partner);
    }

    /**
     * 修改合作商
     * @param partner
     * @return
     */
    @Override
    public int updatePartner(Partner partner) {
        return getBaseMapper().updatePartner(partner);
    }

    /**
     * 根据id查询合作商
     * @param id
     * @return
     */
    @Override
    public Partner selectPartnerById(Integer id) {
        return getBaseMapper().selectPartnerById(id);
    }

    /**
     * 根据id删除合作商
     * @param ids
     * @return
     */
    @Override
    public int deletePartnerByIds(Integer[] ids) {
        return getBaseMapper().deletePartnerByIds(ids);
    }

}




