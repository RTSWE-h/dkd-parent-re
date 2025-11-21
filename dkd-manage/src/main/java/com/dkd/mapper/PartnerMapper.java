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

    /**
     * 查询合作商列表
     * @param partner 查询条件
     * @return 合作商列表
     */
    List<Partner> selectPartnerList(Partner partner);

    /**
     * 查询合作商VO列表（包含节点统计）
     * @param partner 查询条件
     * @return 合作商VO列表
     */
    List<PartnerVo> selectPartnerVoList(Partner partner);

    /**
     * 新增合作商
     * @param partner 合作商信息
     * @return 影响行数
     */
    int insertPartner(Partner partner);

    /**
     * 更新合作商
     * @param partner 合作商信息
     * @return 影响行数
     */
    int updatePartner(Partner partner);

    /**
     * 根据ID查询合作商
     * @param id 合作商ID
     * @return 合作商信息
     */
    Partner selectPartnerById(Integer id);

    /**
     * 根据ID删除合作商
     * @param ids 合作商ID
     * @return 影响行数
     */
    int deletePartnerByIds(Integer[] ids);
}
