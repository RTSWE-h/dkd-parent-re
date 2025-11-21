package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Node;
import com.dkd.domain.Region;
import com.dkd.domain.vo.RegionVo;
import com.dkd.service.RegionService;
import com.dkd.mapper.RegionMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Service实现
* @createDate 2025-11-18 16:26:11
*/
@Service
public class RegionServiceImpl extends ServiceImpl<RegionMapper, Region>
    implements RegionService{

    @Override
    public List<Region> selectRegionList(Region region) {
        return getBaseMapper().selectRegionList(region);
    }

    @Override
    public List<RegionVo> selectRegionVoList(Region region) {
        return getBaseMapper().selectRegionVoList(region);
    }

    @Override
    public Region selectRegionById(Integer id) {
        return getBaseMapper().selectRegionById(id);
    }

    @Override
    public int insertRegion(Region region) {
        return getBaseMapper().insertRegion(region);
    }

    @Override
    public int updateRegion(Region region) {
        return getBaseMapper().updateRegion(region);
    }

    @Override
    public int deleteRegionByIds(Integer[] ids) {
        return getBaseMapper().deleteRegionByIds(ids);
    }
}




