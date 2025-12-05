package com.dkd.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.utils.DateUtils;
import com.dkd.domain.Channel;
import com.dkd.domain.Node;
import com.dkd.domain.VendingMachine;
import com.dkd.domain.VmType;
import com.dkd.mapper.NodeMapper;
import com.dkd.service.ChannelService;
import com.dkd.service.NodeService;
import com.dkd.service.VendingMachineService;
import com.dkd.mapper.VendingMachineMapper;
import com.dkd.service.VmTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
* @author Admin
* @description 针对表【tb_vending_machine(设备表)】的数据库操作Service实现
* @createDate 2025-11-24 11:22:06
*/
@Service
public class VendingMachineServiceImpl extends ServiceImpl<VendingMachineMapper, VendingMachine>
    implements VendingMachineService{

    @Autowired
    private ChannelService channelService;

    @Autowired
    private VmTypeService vmTypeService;

    @Autowired
    private NodeService nodeService;

    /**
     * 查询售货机设备列表
     * @param vendingMachine
     * @return
     */
    @Override
    public List<VendingMachine> selectVendingMachineList(VendingMachine vendingMachine) {
        return getBaseMapper().selectVendingMachineList(vendingMachine);
    }

    /**
     * 根据ID查询售货机设备
     * @param id
     * @return
     */
    @Override
    public VendingMachine selectVendingMachineById(Long id) {
        return getBaseMapper().selectVendingMachineById(id);
    }

    /**
     * 新增售货机设备
     * @param vendingMachine
     * @return
     */
    @Override
    public int insertVendingMachine(VendingMachine vendingMachine) {
        //1.新增设备
        //1-1 生成8位的唯一标识，补充货道编号
        String innerCode = UUID.randomUUID().toString();
        vendingMachine.setInnerCode(innerCode);
        //1-2 查询售货机类型表，补充设备容量
        VmType vmType = vmTypeService.selectVmTypeById(vendingMachine.getVmTypeId());
        vendingMachine.setChannelMaxCapacity(vmType.getChannelMaxCapacity());
        //1-3 查询点位表，补充，区域，点位合作商等信息
        Node node=nodeService.selectNodeById(vendingMachine.getNodeId());
        BeanUtils.copyProperties(node,vendingMachine,"id");
        vendingMachine.setAddr(node.getAddress());
        // 1-4 设备状态
        vendingMachine.setVmStatus(0); //未投放
        vendingMachine.setCreateTime(DateUtils.getNowDate());
        vendingMachine.setUpdateTime(DateUtils.getNowDate());
        //1-5 保存
        int result=getBaseMapper().insertVendingMachine(vendingMachine);

        //2.新增货道
        //2-1 声明货道集合
        List<Channel> channels=new ArrayList<>();
        //2-2 双层for循环
        for (int i = 1; i < vmType.getVmRow(); i++){
            for (int j = 1; j < vmType.getVmCol(); j++){
                Channel channel=new Channel();
                channel.setInnerCode(innerCode);
                channel.setVmId(vendingMachine.getId());
                channel.setChannelCode(i+"-"+j);
                channel.setMaxCapacity(vmType.getChannelMaxCapacity());
                channel.setCreateTime(DateUtils.getNowDate());
                channel.setUpdateTime(DateUtils.getNowDate());
                channels.add(channel);
            }
        }
        //2-3 批量保存
        channelService.insertChannelBatch(channels);
        return result;
    }

    /**
     * 修改售货机设备
     * @param vendingMachine
     * @return
     */
    @Override
    public int updateVendingMachine(VendingMachine vendingMachine) {
        vendingMachine.setUpdateTime(DateUtils.getNowDate());
        return getBaseMapper().updateVendingMachine(vendingMachine);
    }

    /**
     * 删除售货机设备
     * @param ids
     * @return
     */
    @Override
    public int deleteVendingMachineByIds(Long[] ids) {
        return getBaseMapper().deleteVendingMachineByIds(ids);
    }
}




