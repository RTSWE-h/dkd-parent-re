package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.domain.Channel;
import com.dkd.domain.vo.ChannelVo;
import com.dkd.service.ChannelService;
import com.dkd.mapper.ChannelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_channel(售货机货道表)】的数据库操作Service实现
* @createDate 2025-11-24 11:22:30
*/
@Service
public class ChannelServiceImpl extends ServiceImpl<ChannelMapper, Channel>
    implements ChannelService{

    /**
     * 获取售货机货道列表
     * @param channel
     * @return
     */
    @Override
    public List<Channel> selectChannelList(Channel channel) {
        return getBaseMapper().selectChannelList(channel);
    }

    /**
     * 根据ID获取售货机货道信息
     * @param innerCode
     * @return
     */
    @Override
    public ChannelVo selectChannelByInnerCode(String innerCode) {
        return null;
    }

    /**
     * 新增售货机货道
     * @param channel
     * @return
     */
    @Override
    public int insertChannel(Channel channel) {
        return getBaseMapper().insertChannel(channel);
    }

    /**
     * 修改售货机货道
     * @param channel
     * @return
     */
    @Override
    public int updateChannel(Channel channel) {
        return getBaseMapper().updateChannel(channel);
    }

    /**
     * 删除售货机货道
     * @param ids
     * @return
     */
    @Override
    public int deleteChannelByIds(Long[] ids) {
        return getBaseMapper().deleteChannelByIds(ids);
    }
}




