package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.exception.ServiceException;
import com.dkd.domain.Sku;
import com.dkd.service.ChannelService;
import com.dkd.service.SkuService;
import com.dkd.mapper.SkuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_sku(商品表)】的数据库操作Service实现
*/
@Service
public class SkuServiceImpl extends ServiceImpl<SkuMapper, Sku>
    implements SkuService{

    @Autowired
    private ChannelService channelService;

    /**
     * 查询商品列表
     * @param sku
     * @return
     */
    @Override
    public List<Sku> selectSkuList(Sku sku) {
        return getBaseMapper().selectSkuList(sku);
    }

    /**
     * 根据id查看详情
     * @param skuId
     * @return
     */
    @Override
    public Sku selectSkuById(Long skuId) {
        return getBaseMapper().selectSkuById(skuId);
    }

    /**
     * 新增商品
     * @param sku
     * @return
     */
    @Override
    public int insertSku(Sku sku) {
        return getBaseMapper().insertSku(sku);
    }

    /**
     * 修改商品
     * @param sku
     * @return
     */
    @Override
    public int updateSku(Sku sku) {
        return getBaseMapper().updateSku(sku);
    }

    /**
     * 删除商品
     * @param skuIds
     * @return
     */
    @Override
    public int deleteSkuByIds(Long[] skuIds) {
        //1.判断商品的id集合是否有关联货道
        int count=channelService.countChannelBySkuIds(skuIds);
        if(count>0){
            throw new ServiceException("商品有货道关联，无法删除");
        }
        return getBaseMapper().deleteSkuByIds(skuIds);
    }

    /**
     * 批量新增货道
     * @param list
     * @return
     */
    @Override
    public int insertSkuBatch(List<Sku> list) {
        return getBaseMapper().insertSkuBatch(list);
    }
}
