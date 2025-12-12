package com.dkd.mapper;

import com.dkd.domain.Channel;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dkd.domain.vo.ChannelVo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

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

    /**
     *  根据售货机编号查询售货机货道
     * @param innerCode
     * @return
     */
    List<ChannelVo> selectChannelByInnerCode(String innerCode);

    /**
     * 根据售货机编号和货道编号查询售货机货道信息
     * @return
     */
    @Select("select * from tb_channel where inner_code=#{innerCode} and channel_code=#{channelCode}")
    Channel getChannelInfo(@Param("innerCode") String innerCode,@Param("channelCode") String channelCode);

    /**
     * 批量更新售货机货道信息
     * @param channels
     * @return 影响行数
     */
    int updateChannelBatch(List<Channel> channels);

    /**
     * 批量新增售货机货道信息
     * @param channels
     * @return 影响行数
     */
    int insertChannelBatch(List<Channel> channels);

    /**
     * 根据商品ID查询售货机货道数量
     * @param skuIds
     * @return
     */
    int countChannelBySkuIds(Long[] skuIds);
}




