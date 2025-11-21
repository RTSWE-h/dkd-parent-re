package com.dkd.mapper;

import com.dkd.domain.Role;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_role(工单角色表)】的数据库操作Mapper
* @createDate 2025-11-21 09:14:28
* @Entity com.dkd.domain.Role
*/
public interface RoleMapper extends BaseMapper<Role> {

    /**
     * 获取角色列表
     * @param role 查询条件
     * @return 角色列表
     */
    List<Role> selectRoleList(Role role);

    /**
     * 根据ID查询角色
     * @param roleId 角色ID
     * @return 角色信息
     */
    Role selectRoleById(Integer roleId);

    /**
     * 新增角色
     * @param role 角色信息
     * @return 影响行数
     */
    int insertRole(Role role);

    /**
     * 更新角色
     * @param role 角色信息
     * @return 影响行数
     */
    int updateRole(Role role);

    /**
     * 批量删除角色
     * @param roleIds 角色ID
     * @return 影响行数
     */
    int deleteRoleByIds(Integer[] roleIds);
}




