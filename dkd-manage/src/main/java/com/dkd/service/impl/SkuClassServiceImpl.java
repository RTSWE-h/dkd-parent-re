package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.SkuClass;
import com.dkd.service.SkuClassService;
import com.dkd.mapper.SkuClassMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_sku_class(商品类型表)】的数据库操作Service实现
*/
@Service
public class SkuClassServiceImpl extends ServiceImpl<SkuClassMapper, SkuClass>
    implements SkuClassService{

    /**
     * 查询商品类型列表
     * @param skuClass
     * @return
     */
    @Override
    public List<SkuClass> selectSkuClassList(SkuClass skuClass) {
        return getBaseMapper().selectSkuClassList(skuClass);
    }

    /**
     * 根据id查看详情
     * @param classId
     * @return
     */
    @Override
    public SkuClass selectSkuClassById(Integer classId) {
        return getBaseMapper().selectSkuClassById(classId);
    }

    /**
     * 新增商品类型
     * @param skuClass
     * @return
     */
    @Override
    public int insertSkuClass(SkuClass skuClass) {
        return getBaseMapper().insertSkuClass(skuClass);
    }

    /**
     * 修改商品类型
     * @param skuClass
     * @return
     */
    @Override
    public int updateSkuClass(SkuClass skuClass) {
        return getBaseMapper().updateSkuClass(skuClass);
    }

    /**
     * 删除商品类型
     * @param classIds
     * @return
     */
    @Override
    public int deleteSkuClassByIds(Integer[] classIds) {
        return getBaseMapper().deleteSkuClassByIds(classIds);
    }
}
