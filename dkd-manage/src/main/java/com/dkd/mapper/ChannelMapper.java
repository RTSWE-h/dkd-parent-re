package com.dkd.mapper;

import com.dkd.domain.Channel;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_channel(售货机货道表)】的数据库操作Mapper
* @createDate 2025-11-24 11:22:30
* @Entity com.dkd.domain.Channel
*/
public interface ChannelMapper extends BaseMapper<Channel> {

    /**
     * 查询售货机货道列表
     * @param channel
     * @return
     */
    List<Channel> selectChannelList(Channel channel);

    /**
     * 根据ID查询售货机货道
     * @param id
     * @return
     */
    Channel selectChannelById(Long id);

    /**
     * 新增售货机货道
     * @param channel
     * @return
     */
    int insertChannel(Channel channel);

    /**
     * 修改售货机货道
     * @param channel
     * @return
     */
    int updateChannel(Channel channel);

    /**
     * 批量删除售货机货道
     * @param ids
     * @return
     */
    int deleteChannelByIds(Long[] ids);
}




