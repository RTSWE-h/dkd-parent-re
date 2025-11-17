package com.mapper;

import com.domain.Region;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Mapper
* @createDate 2025-11-12 11:28:48
* @Entity com.domain.Region
*/
public interface RegionMapper extends BaseMapper<Region> {

    List<Region> selectRegionList(Region region);
}




