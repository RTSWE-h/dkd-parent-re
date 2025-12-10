// 文件路径: src/main/java/com/dkd/service/impl/TaskServiceImpl.java
package com.dkd.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dkd.common.utils.DateUtils;
import com.dkd.common.utils.bean.BeanUtils;
import com.dkd.domain.Task;
import com.dkd.domain.TaskDetails;
import com.dkd.domain.dto.TaskDetailsDto;
import com.dkd.domain.dto.TaskDto;
import com.dkd.domain.vo.TaskVo;
import com.dkd.mapper.TaskMapper;
import com.dkd.service.TaskDetailsService;
import com.dkd.service.TaskService;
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
        //1.将dto转化为po
        Task task =new Task();
        task.setCreateType(taskDto.getCreateType());
        task.setInnerCode(taskDto.getInnerCode());
        task.setUserId(taskDto.getUserId());
        task.setProductTypeId(taskDto.getProductTypeId());
        task.setDesc(taskDto.getDesc());
        task.setTaskCode(generateTaskCode());
        task.setCreateTime(DateUtils.getNowDate());

        List<TaskDetails> details = taskDto.getDetails().stream().map(dto ->{
            TaskDetails taskDetails= BeanUtil.copyProperties(dto,TaskDetails.class); //将TaskDetailsDto转化为TaskDetails
            taskDetails.setTaskId(task.getTaskId()); //设置工单ID
            return taskDetails;
        }).collect(Collectors.toList());

        taskDetailsService.insertTaskDetailsBatch(details);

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
        return getBaseMapper().cancelTask(task);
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

}
