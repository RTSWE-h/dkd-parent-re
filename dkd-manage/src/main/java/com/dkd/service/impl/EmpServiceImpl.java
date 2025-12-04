package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.utils.DateUtils;
import com.dkd.domain.Emp;
import com.dkd.mapper.RegionMapper;
import com.dkd.mapper.RoleMapper;
import com.dkd.service.EmpService;
import com.dkd.mapper.EmpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_emp(工单员工表)】的数据库操作Service实现
* @createDate 2025-11-21 09:14:02
*/
@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper, Emp>
    implements EmpService{
    @Autowired
    private RegionMapper regionMapper;

    @Autowired
    private RoleMapper roleMapper;

    /**
     * 查询员工列表
     * @param emp
     * @return
     */
    @Override
    public List<Emp> selectEmpList(Emp emp) {
        return getBaseMapper().selectEmpList(emp);
    }

    /**
     * 根据ID查询员工
     * @param id
     * @return
     */
    @Override
    public Emp selectEmpById(Integer id) {
        return getBaseMapper().selectEmpById(id);
    }

    /**
     * 新增员工
     * @param emp
     * @return
     */
    @Override
    public int insertEmp(Emp emp) {
        //添加区域名称
        emp.setRegionName(regionMapper.selectRegionById(emp.getRegionId()).getRegionName());
        //添加角色名称
        emp.setRoleCode(roleMapper.selectRoleById(emp.getRoleId()).getRoleCode());
        emp.setRoleName(roleMapper.selectRoleById(emp.getRoleId()).getRoleName());
        emp.setCreateTime(DateUtils.getNowDate());
        return getBaseMapper().insertEmp(emp);
    }

    /**
     * 修改员工
     * @param emp 员工信息
     * @return
     */
    @Override
    public int updateEmp(Emp emp) {
        emp.setUpdateTime(DateUtils.getNowDate());
        return getBaseMapper().updateEmp(emp);
    }

    /**
     * 根据ID批量删除员工
     * @param ids 员工ID
     * @return
     */
    @Override
    public int deleteEmpByIds(Integer[] ids) {
        return getBaseMapper().deleteEmpByIds(ids);
    }

    /**
     * 根据设备编号查询员工信息
     * @param innerCode
     * @return
     */
    @Override
    public Emp operationList(String innerCode) {
        return getBaseMapper().operationList(innerCode);
    }
}




