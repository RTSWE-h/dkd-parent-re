package com.service;

import com.domain.Region;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Service
* @createDate 2025-11-12 11:28:48
*/
public interface RegionService extends IService<Region> {

    List<Region> selectRegionList(Region region);
}
