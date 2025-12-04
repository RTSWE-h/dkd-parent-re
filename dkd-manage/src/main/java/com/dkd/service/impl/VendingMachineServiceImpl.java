package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.utils.DateUtils;
import com.dkd.domain.Node;
import com.dkd.domain.VendingMachine;
import com.dkd.mapper.NodeMapper;
import com.dkd.service.VendingMachineService;
import com.dkd.mapper.VendingMachineMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author Admin
* @description 针对表【tb_vending_machine(设备表)】的数据库操作Service实现
* @createDate 2025-11-24 11:22:06
*/
@Service
public class VendingMachineServiceImpl extends ServiceImpl<VendingMachineMapper, VendingMachine>
    implements VendingMachineService{

    /**
     * 查询售货机设备列表
     * @param vendingMachine
     * @return
     */
    @Override
    public List<VendingMachine> selectVendingMachineList(VendingMachine vendingMachine) {
        return getBaseMapper().selectVendingMachineList(vendingMachine);
    }

    /**
     * 根据ID查询售货机设备
     * @param id
     * @return
     */
    @Override
    public VendingMachine selectVendingMachineById(Long id) {
        return getBaseMapper().selectVendingMachineById(id);
    }

    /**
     * 新增售货机设备
     * @param vendingMachine
     * @return
     */
    @Override
    public int insertVendingMachine(VendingMachine vendingMachine) {
        vendingMachine.setCreateTime(DateUtils.getNowDate());
        return getBaseMapper().insertVendingMachine(vendingMachine);
    }

    /**
     * 修改售货机设备
     * @param vendingMachine
     * @return
     */
    @Override
    public int updateVendingMachine(VendingMachine vendingMachine) {
        vendingMachine.setUpdateTime(DateUtils.getNowDate());
        return getBaseMapper().updateVendingMachine(vendingMachine);
    }

    /**
     * 删除售货机设备
     * @param ids
     * @return
     */
    @Override
    public int deleteVendingMachineByIds(Long[] ids) {
        return getBaseMapper().deleteVendingMachineByIds(ids);
    }
}




