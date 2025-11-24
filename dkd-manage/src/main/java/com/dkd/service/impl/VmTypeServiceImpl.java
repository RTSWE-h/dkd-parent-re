package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.VmType;
import com.dkd.service.VmTypeService;
import com.dkd.mapper.VmTypeMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_vm_type(设备类型表)】的数据库操作Service实现
* @createDate 2025-11-24 11:22:21
*/
@Service
public class VmTypeServiceImpl extends ServiceImpl<VmTypeMapper, VmType>
    implements VmTypeService{

}




