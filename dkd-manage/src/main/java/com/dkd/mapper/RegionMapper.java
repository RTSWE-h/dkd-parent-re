package com.dkd.mapper;

import com.dkd.domain.Node;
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

    /**
     * 查询区域列表
     * @param region 查询条件
     * @return 区域列表
     */
    List<Region> selectRegionList(Region region);

    /**
     * 查询区域VO列表（包含节点统计）
     * @param region 查询条件
     * @return 区域VO列表
     */
    List<RegionVo> selectRegionVoList(Region region);

    /**
     * 根据ID查询区域
     * @param id 区域ID
     * @return 区域信息
     */
    Region selectRegionById(Integer id);

    /**
     * 新增区域
     * @param region 区域信息
     * @return 影响行数
     */
    int insertRegion(Region region);

    /**
     * 更新区域
     * @param region 区域信息
     * @return 影响行数
     */
    int updateRegion(Region region);

    /**
     * 根据ID删除区域
     * @param ids 区域ID
     * @return 影响行数
     */
    int deleteRegionByIds(Integer[] ids);

}
