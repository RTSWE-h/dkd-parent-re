package com.dkd.service;

import com.dkd.domain.SkuClass;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_sku_class(商品类型表)】的数据库操作Service
*/
public interface SkuClassService extends IService<SkuClass> {

    /**
     * 查询商品类型列表
     * @param skuClass
     * @return
     */
    List<SkuClass> selectSkuClassList(SkuClass skuClass);

    /**
     * 根据id查询详情
     * @param classId
     * @return
     */
    SkuClass selectSkuClassById(Integer classId);

    /**
     * 新增商品类型
     * @param skuClass
     * @return
     */
    int insertSkuClass(SkuClass skuClass);

    /**
     * 修改商品类型
     * @param skuClass
     * @return
     */
    int updateSkuClass(SkuClass skuClass);

    /**
     * 删除商品类型
     * @param classIds
     * @return
     */
    int deleteSkuClassByIds(Integer[] classIds);
}
