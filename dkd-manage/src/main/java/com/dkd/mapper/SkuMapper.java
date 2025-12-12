package com.dkd.mapper;

import com.dkd.domain.Sku;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_sku(商品表)】的数据库操作Mapper
* @Entity com.dkd.domain.Sku
*/
public interface SkuMapper extends BaseMapper<Sku> {

    /**
     * 查询商品列表
     * @param sku
     * @return
     */
    List<Sku> selectSkuList(Sku sku);

    /**
     * 根据id查询详情
     * @param skuId
     * @return
     */
    Sku selectSkuById(Long skuId);

    /**
     * 新增商品
     * @param sku
     * @return
     */
    int insertSku(Sku sku);

    /**
     * 修改商品
     * @param sku
     * @return
     */
    int updateSku(Sku sku);

    /**
     * 删除商品
     * @param skuIds
     * @return
     */
    int deleteSkuByIds(Long[] skuIds);

    /**
     * 批量新增商品
     * @param list
     * @return
     */
    int insertSkuBatch(List<Sku> list);
}
