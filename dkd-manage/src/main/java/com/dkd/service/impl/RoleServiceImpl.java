package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Role;
import com.dkd.service.RoleService;
import com.dkd.mapper.RoleMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_role(工单角色表)】的数据库操作Service实现
* @createDate 2025-11-21 09:14:28
*/
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role>
    implements RoleService{

    /**
     * 查询角色列表
     * @param role
     * @return
     */
    @Override
    public List<Role> selectRoleList(Role role) {
        return getBaseMapper().selectRoleList(role);
    }

    /**
     * 根据ID查询角色
     * @param roleId
     * @return
     */
    @Override
    public Role selectRoleById(Integer roleId) {
        return getBaseMapper().selectRoleById(roleId);
    }

    /**
     * 新增角色
     * @param role
     * @return
     */
    @Override
    public int insertRole(Role role) {
        return getBaseMapper().insertRole(role);
    }

    /**
     * 修改角色
     * @param role
     * @return
     */
    @Override
    public int updateRole(Role role) {
        return getBaseMapper().updateRole(role);
    }

    /**
     * 批量删除角色
     * @param roleIds
     * @return
     */
    @Override
    public int deleteRoleByIds(Integer[] roleIds) {
        return getBaseMapper().deleteRoleByIds(roleIds);
    }

}




