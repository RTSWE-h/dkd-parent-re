package com.dkd.service;

import com.dkd.domain.Region;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dkd.domain.vo.RegionVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Service
* @createDate 2025-11-18 16:26:11
*/
public interface RegionService extends IService<Region> {

    List<Region> selectRegionList(Region region);

    List<RegionVo> selectRegionVoList(Region region);
}
