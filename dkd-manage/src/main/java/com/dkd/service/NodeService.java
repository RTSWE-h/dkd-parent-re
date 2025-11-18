package com.dkd.service;

import com.dkd.domain.Node;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dkd.domain.vo.NodeVo;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_node(点位表)】的数据库操作Service
* @createDate 2025-11-18 16:27:23
*/
public interface NodeService extends IService<Node> {

    List<Node> selectNodeList(Node node);

    List<NodeVo> selectNodeVoList(Node node);
}
