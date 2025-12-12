// 文件路径: src/main/java/com/dkd/service/impl/TaskServiceImpl.java
package com.dkd.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.constant.DkdContants;
import com.dkd.common.exception.ServiceException;
import com.dkd.common.utils.DateUtils;
import com.dkd.common.utils.bean.BeanUtils;
import com.dkd.domain.Emp;
import com.dkd.domain.Task;
import com.dkd.domain.TaskDetails;
import com.dkd.domain.VendingMachine;
import com.dkd.domain.dto.TaskDetailsDto;
import com.dkd.domain.dto.TaskDto;
import com.dkd.domain.vo.TaskVo;
import com.dkd.mapper.TaskMapper;
import com.dkd.service.EmpService;
import com.dkd.service.TaskDetailsService;
import com.dkd.service.TaskService;
import com.dkd.service.VendingMachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.cache.CacheProperties;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Admin
 * @description 针对表【tb_task(工单表)】的数据库操作Service实现
 */
@Service
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements TaskService {

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private TaskDetailsService taskDetailsService;

    @Autowired
    private VendingMachineService vendingMachineService;

    @Autowired
    private EmpService empService;

    @Autowired
    private TaskMapper taskMapper;

    @Override
    public List<TaskVo> selectTaskVoList(Task task) {
        return getBaseMapper().selectTaskVoList(task);
    }

    @Override
    public Task selectTaskById(Long taskId) {
        return getBaseMapper().selectTaskById(taskId);
    }

    @Override
    public int insertTask(TaskDto taskDto) {
        //1.检查售货机状态与工单类型是否相符
        VendingMachine vm = vendingMachineService.selectVendingMachineByInnerCode(taskDto.getInnerCode());
        if (vm==null){
            throw new ServiceException("售货机不存在");
        }
        //2,检验售货机状态与工单类型是否相符
        checkTaskType(vm.getVmStatus(),taskDto.getProductTypeId());
        //3.检查设备是否有未完成的同类型工单
        hasTask(taskDto);
        //4.检查工单创建者
        Emp emp = empService.selectEmpById(taskDto.getUserId());
        if (emp==null){
            throw new ServiceException("员工不存在");
        }
        if (!emp.getRegionId().equals(vm.getRegionId())){
            throw new ServiceException("售货机与员工不在同一区域");
        }
        //5.将dto转化为po
        Task task =BeanUtil.copyProperties(taskDto,Task.class);
        task.setTaskCode(generateTaskCode());
        task.setTaskStatus(DkdContants.TASK_STATUS_CREATE);
        task.setUserName(emp.getUserName());
        task.setRegionId(Long.valueOf((vm.getRegionId())));
        task.setAddr(vm.getAddr());
        task.setCreateTime(DateUtils.getNowDate());

        if (taskDto.getProductTypeId().equals(DkdContants.TASK_TYPE_SUPPLY)){
            List<TaskDetailsDto> details=taskDto.getDetails();
            if(CollUtil.isEmpty(details)){
                throw new ServiceException("工单详情不能为空");
            }
            //将dto转化为po
            List<TaskDetails> taskDetailsList = details.stream().map(dto -> {
                TaskDetails taskDetails = BeanUtil.copyProperties(dto, TaskDetails.class); //将TaskDetailsDto转化为TaskDetails
                taskDetails.setTaskId(task.getTaskId()); //设置工单ID
                return taskDetails;
            }).collect(Collectors.toList());

            taskDetailsService.insertTaskDetailsBatch(taskDetailsList);
        }

        return getBaseMapper().insertTask(task);
    }

    @Override
    public int updateTask(Task task) {
        task.setUpdateTime(DateUtils.getNowDate());
        return getBaseMapper().updateTask(task);
    }

    @Override
    public int deleteTaskByIds(Long[] taskIds) {
        return getBaseMapper().deleteTaskByIds(taskIds);
    }

    @Override
    public int cancelTask(Task task) {
        if (task.getTaskStatus()==DkdContants.TASK_STATUS_CANCEL){
            throw new ServiceException("工单已取消");
        }
        if (task.getTaskStatus()==DkdContants.TASK_STATUS_FINISH){
            throw new ServiceException("工单已完成");
        }
        task.setTaskStatus(DkdContants.TASK_STATUS_CANCEL);
        task.setUpdateTime(DateUtils.getNowDate());
        return getBaseMapper().updateTask(task);
    }

    private String generateTaskCode(){
        //获取当前日期,格式为yyyyMMdd
        String date= DateUtils.getDate().replaceAll("-","");
        //根据日期生成Redis键
        String key="task:code:"+date;
        //判断key的存在
        if (!redisTemplate.hasKey(key)){
            //如果key不存在,则设置key的过期时间为1天
            redisTemplate.opsForValue().set(key,1, Duration.ofDays(1));
            //返回工单编号(日期+0001)
            return date+"0001";
        }
        //如果key存在,计数器+1(00012),确保字符串长度为4位
        return date+ StrUtil.padPre(redisTemplate.opsForValue().increment(key).toString(),4,'0');

    }

    private void hasTask(TaskDto taskDto) {
        //创建Task对象,并设置设备编号和工单类型,以及工单状态为进行中
        Task task=new Task();
        task.setInnerCode(taskDto.getInnerCode());
        task.setProductTypeId(taskDto.getProductTypeId());
        task.setTaskStatus(DkdContants.TASK_STATUS_PROGRESS);
        //查看是否有符合的工单
        List<Task> taskList=taskMapper.selectTaskList(task);
        //如果存在未完成的同类型工单,则返回异常
        if (taskList!=null&&taskList.size()>0){
            throw new ServiceException(("售货机有未完成的工单"));
        }
    }

    private void checkTaskType(Integer vmStatus,Integer productTypeId){
        //投放处于运行,抛出异常
        if (productTypeId == DkdContants.TASK_TYPE_DEPLOY && vmStatus==DkdContants.VM_STATUS_RUNNING){
            throw new ServiceException(("售货机处于运行状态,请勿投放"));
        }
        //维修处于不运行,抛出异常
        if (productTypeId == DkdContants.TASK_TYPE_REPAIR&&vmStatus!=DkdContants.VM_STATUS_RUNNING){
            throw new ServiceException(("售货机处于不运行状态,请勿维修"));
        }
        //补货处于不运行,抛出异常
        if (productTypeId == DkdContants.TASK_TYPE_SUPPLY&&vmStatus!=DkdContants.VM_STATUS_RUNNING){
            throw new ServiceException(("售货机处于不运行状态,请勿补货"));
        }
        //撤机处于不运行,抛出异常
        if (productTypeId == DkdContants.TASK_TYPE_REVOKE&&vmStatus!=DkdContants.VM_STATUS_RUNNING){
            throw new ServiceException(("售货机处于不运行状态,请勿撤机"));
        }
    }

}
