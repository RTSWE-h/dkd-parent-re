package com.dkd.mapper;

import com.dkd.domain.Emp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_emp(工单员工表)】的数据库操作Mapper
* @createDate 2025-11-21 09:14:02
* @Entity com.dkd.domain.Emp
*/
public interface EmpMapper extends BaseMapper<Emp> {

    /**
     * 查询员工列表
     * @param emp
     * @return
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
     * @param emp
     * @return
     */
    int insertEmp(Emp emp);

    /**
     * 修改员工
     * @param emp
     * @return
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
     * @param innerCode
     * @return
     */
    Emp operationList(String innerCode);
}




