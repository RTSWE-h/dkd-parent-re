package com.dkd.mapper;

import com.dkd.domain.Node;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dkd.domain.vo.NodeVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_node(点位表)】的数据库操作Mapper
* @createDate 2025-11-18 16:27:23
* @Entity com.dkd.domain.Node
*/
public interface NodeMapper extends BaseMapper<Node> {

    /**
     * 查询节点列表
     * @param node 查询条件
     * @return 节点列表
     */
    List<Node> selectNodeList(Node node);

    /**
     * 查询节点VO列表（包含区域和合作商信息）
     * @param node 查询条件
     * @return 节点VO列表
     */
    List<NodeVo> selectNodeVoList(Node node);

    /**
     * 根据ID查询节点
     * @param id 节点ID
     * @return 节点信息
     */
    Node selectNodeById(Integer id);

    /**
     * 新增节点
     * @param node 节点信息
     * @return 影响行数
     */
    int insertNode(Node node);

    /**
     * 更新节点
     * @param node 节点信息
     * @return 影响行数
     */
    int updateNode(Node node);

    /**
     * 根据ID删除节点
     * @param ids 节点ID
     * @return 影响行数
     */
    int deleteNodeByIds(Integer[] ids);
}
