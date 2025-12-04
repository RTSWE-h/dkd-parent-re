package com.dkd.domain.vo;

import com.dkd.domain.Task;
import com.dkd.domain.TaskType;
import lombok.Data;

@Data
public class TaskVo extends Task {

    private TaskType taskType;

}
