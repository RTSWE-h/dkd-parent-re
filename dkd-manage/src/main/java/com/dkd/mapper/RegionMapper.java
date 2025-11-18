package com.dkd.mapper;

import com.dkd.domain.Region;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dkd.domain.vo.RegionVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Mapper
* @createDate 2025-11-18 16:26:11
* @Entity com.dkd.domain.Region
*/
public interface RegionMapper extends BaseMapper<Region> {

    List<Region> selectRegionList(Region region);

    List<RegionVo> selectRegionVoList(Region region);
}




