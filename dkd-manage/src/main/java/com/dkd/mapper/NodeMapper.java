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

    List<Node> selectNodeList(Node node);

    List<NodeVo> selectNodeVoList(Node node);
}




