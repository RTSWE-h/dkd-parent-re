package com.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.domain.Region;
import com.service.RegionService;
import com.mapper.RegionMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_region(区域表)】的数据库操作Service实现
* @createDate 2025-11-12 11:28:48
*/
@Service
public class RegionServiceImpl extends ServiceImpl<RegionMapper, Region>
    implements RegionService{

}




