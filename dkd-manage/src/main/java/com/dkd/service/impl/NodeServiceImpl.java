package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Node;
import com.dkd.domain.vo.NodeVo;
import com.dkd.service.NodeService;
import com.dkd.mapper.NodeMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_node(点位表)】的数据库操作Service实现
* @createDate 2025-11-18 16:27:23
*/
@Service
public class NodeServiceImpl extends ServiceImpl<NodeMapper, Node>
    implements NodeService{

    @Override
    public List<Node> selectNodeList(Node node) {
        return getBaseMapper().selectNodeList(node);
    }

    @Override
    public List<NodeVo> selectNodeVoList(Node node) {
        return getBaseMapper().selectNodeVoList(node);
    }

    @Override
    public Node selectNodeById(Integer id) {
        return getBaseMapper().selectNodeById(id);
    }

    @Override
    public int insertNode(Node node) {
        return getBaseMapper().insertNode(node);
    }

    @Override
    public int updateNode(Node node) {
        return getBaseMapper().updateNode(node);
    }

    @Override
    public int deleteNodeByIds(Integer[] ids) {
        return getBaseMapper().deleteNodeByIds(ids);
    }
}




