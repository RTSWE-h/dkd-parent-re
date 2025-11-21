package com.dkd.service;

import com.dkd.domain.Role;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_role(工单角色表)】的数据库操作Service
* @createDate 2025-11-21 09:14:28
*/
public interface RoleService extends IService<Role> {
    /**
     * 查询角色列表
     * @param role
     * @return
     */
    List<Role> selectRoleList(Role role);

    /**
     * 根据ID查询角色
     * @param roleId
     * @return
     */
    Role selectRoleById(Integer roleId);

    /**
     * 新增角色
     * @param role
     * @return
     */
    int insertRole(Role role);

    /**
     * 修改角色
     * @param role
     * @return
     */
    int updateRole(Role role);

    /**
     * 根据ID删除角色
     * @param roleIds
     * @return
     */
    int deleteRoleByIds(Integer[] roleIds);
}
