package com.dkd.service;

import com.dkd.common.core.domain.AjaxResult;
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
    /**
     * 查询合作商列表
     * @param partner
     * @return
     */
    List<Partner> selectPartnerList(Partner partner);

    /**
     * 查询合作商列表
     * @param partner
     * @return
     */
    List<PartnerVo> selectPartnerVoList(Partner partner);

    /**
     * 添加合作商
     * @param partner
     * @return
     */
    int insertPartner(Partner partner);

    /**
     * 修改合作商
     * @param partner
     * @return
     */
    int updatePartner(Partner partner);

    /**
     * 根据id查询合作商
     * @param id
     * @return
     */
    Partner selectPartnerById(Integer id);

    /**
     * 根据id删除合作商
     * @param ids
     * @return
     */
    int deletePartnerByIds(Integer[] ids);
}
