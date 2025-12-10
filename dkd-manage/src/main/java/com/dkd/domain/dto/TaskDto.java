package com.dkd.domain.dto;

import com.dkd.domain.TaskDetails;
import lombok.Data;

import java.util.List;

@Data
public class TaskDto {

    private Integer createType;
    private String innerCode;
    private Integer userId;
    private Integer assignorId;
    private Integer productTypeId;
    private String desc;
    private List<TaskDetailsDto> details;

}
