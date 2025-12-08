package com.dkd.service;

import com.dkd.domain.VendingMachine;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_vending_machine(设备表)】的数据库操作Service
* @createDate 2025-11-24 11:22:06
*/
public interface VendingMachineService extends IService<VendingMachine> {

    /**
     * 查询售货机设备列表
     * @param vendingMachine
     * @return
     */
    List<VendingMachine> selectVendingMachineList(VendingMachine vendingMachine);

    /**
     * 根据ID查询售货机设备
     * @param id
     * @return
     */
    VendingMachine selectVendingMachineById(Long id);

    /**
     * 新增售货机设备
     * @param vendingMachine
     * @return
     */
    int insertVendingMachine(VendingMachine vendingMachine);

    /**
     * 修改售货机设备
     * @param vendingMachine
     * @return
     */
    int updateVendingMachine(VendingMachine vendingMachine);

    /**
     * 批量删除售货机设备
     * @param ids
     * @return
     */
    int deleteVendingMachineByIds(Long[] ids);

    /**
     * 根据设备编号查询售货机设备
     * @param innerCode
     * @return
     */
    VendingMachine selectVendingMachineByInnerCode(String innerCode);
}
