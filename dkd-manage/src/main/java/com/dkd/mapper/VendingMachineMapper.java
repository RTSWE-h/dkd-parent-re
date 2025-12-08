package com.dkd.mapper;

import com.dkd.domain.VendingMachine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_vending_machine(设备表)】的数据库操作Mapper
* @createDate 2025-11-24 11:22:06
* @Entity com.dkd.domain.VendingMachine
*/
public interface VendingMachineMapper extends BaseMapper<VendingMachine> {

    /**
     * 查询售货机列表
     * @param vendingMachine
     * @return
     */
    List<VendingMachine> selectVendingMachineList(VendingMachine vendingMachine);

    /**
     * 根据ID查询售货机
     * @param id
     * @return
     */
    VendingMachine selectVendingMachineById(Long id);

    /**
     * 新增售货机
     * @param vendingMachine
     * @return
     */
    int insertVendingMachine(VendingMachine vendingMachine);

    /**
     * 修改售货机
     * @param vendingMachine
     * @return
     */
    int updateVendingMachine(VendingMachine vendingMachine);

    /**
     * 批量删除售货机
     * @param ids
     * @return
     */
    int deleteVendingMachineByIds(Long[] ids);

    /**
     * 根据内部编号查询售货机
     * @param innerCode
     * @return
     */
    VendingMachine selectVendingMachineByInnerCode(String innerCode);
}




