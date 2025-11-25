package com.dkd.mapper;

import com.dkd.domain.VmType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_vm_type(设备类型表)】的数据库操作Mapper
* @createDate 2025-11-24 11:22:21
* @Entity com.dkd.domain.VmType
*/
public interface VmTypeMapper extends BaseMapper<VmType> {

    /**
     * 查询设备类型列表
     * @param vmType
     * @return
     */
    List<VmType> selectVmTypeList(VmType vmType);

    /**
     * 根据ID查询设备类型
     * @param id
     * @return
     */
    VmType selectVmTypeById(Integer id);

    /**
     * 新增设备类型
     * @param vmType
     * @return
     */
    int insertVmType(VmType vmType);

    /**
     * 修改设备类型
     * @param vmType
     * @return
     */
    int updateVmType(VmType vmType);

    /**
     * 批量删除设备类型
     * @param ids
     * @return
     */
    int deleteVmTypeByIds(Integer[] ids);
}




