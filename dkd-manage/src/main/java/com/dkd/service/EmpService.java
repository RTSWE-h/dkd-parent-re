package com.dkd.service;

import com.dkd.domain.Emp;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_emp(工单员工表)】的数据库操作Service
* @createDate 2025-11-21 09:14:02
*/
public interface EmpService extends IService<Emp> {

    /**
     * 查询员工列表
     * @param emp 查询条件
     * @return 员工列表
     */
    List<Emp> selectEmpList(Emp emp);

    /**
     * 根据ID查询员工
     * @param id
     * @return
     */
    Emp selectEmpById(Integer id);

    /**
     * 新增员工
     * @param emp 员工信息
     * @return 员工信息
     */
    int insertEmp(Emp emp);

    /**
     * 更新员工
     * @param emp 员工信息
     * @return 员工信息
     */
    int updateEmp(Emp emp);

    /**
     * 根据ID批量删除员工
     * @param ids
     * @return
     */
    int deleteEmpByIds(Integer[] ids);

    /**
     * 根据设备编号查询员工信息
     *
     * @param innerCode
     * @return
     */
    Emp operationList(String innerCode);
}
