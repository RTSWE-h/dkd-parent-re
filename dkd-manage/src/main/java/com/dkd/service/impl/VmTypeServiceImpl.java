package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.VmType;
import com.dkd.service.VmTypeService;
import com.dkd.mapper.VmTypeMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_vm_type(设备类型表)】的数据库操作Service实现
* @createDate 2025-11-24 11:22:21
*/
@Service
public class VmTypeServiceImpl extends ServiceImpl<VmTypeMapper, VmType>
    implements VmTypeService{

    /**
     * 查询VmType列表
     * @param vmType
     * @return
     */
    @Override
    public List<VmType> selectVmTypeList(VmType vmType) {
        return getBaseMapper().selectVmTypeList(vmType);
    }

    /**
     * 根据ID获取VmType详细信息
     * @param id
     * @return
     */
    @Override
    public VmType selectVmTypeById(Integer id) {
        return getBaseMapper().selectVmTypeById(id);
    }

    /**
     * 新增VmType
     * @param vmType
     * @return
     */
    @Override
    public int insertVmType(VmType vmType) {
        return getBaseMapper().insertVmType(vmType);
    }

    /**
     * 修改VmType
     * @param vmType
     * @return
     */
    @Override
    public int updateVmType(VmType vmType) {
        return getBaseMapper().updateVmType(vmType);
    }

    /**
     * 批量删除VmType
     * @param ids
     * @return
     */
    @Override
    public int deleteVmTypeByIds(Integer[] ids) {
        return getBaseMapper().deleteVmTypeByIds(ids);
    }
}




