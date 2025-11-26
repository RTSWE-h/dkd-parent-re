package com.dkd.service;

import com.dkd.domain.Channel;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_channel(售货机货道表)】的数据库操作Service
* @createDate 2025-11-24 11:22:30
*/
public interface ChannelService extends IService<Channel> {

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
     * 删除售货机货道
     * @param ids
     * @return
     */
    int deleteChannelByIds(Long[] ids);
}
