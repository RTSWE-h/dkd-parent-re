package com.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.domain.Node;
import com.service.NodeService;
import com.mapper.NodeMapper;
import org.springframework.stereotype.Service;

/**
* @author Admin
* @description 针对表【tb_node(点位表)】的数据库操作Service实现
* @createDate 2025-11-12 11:42:59
*/
@Service
public class NodeServiceImpl extends ServiceImpl<NodeMapper, Node>
    implements NodeService{

}




