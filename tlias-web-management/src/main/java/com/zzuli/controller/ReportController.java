package com.zzuli.controller;


import com.zzuli.pojo.ClazzCount;
import com.zzuli.pojo.JobOption;
import com.zzuli.pojo.Result;
import com.zzuli.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        JobOption empJobData = reportService.getEmpJobData();
        return Result.success(empJobData);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        List<Map<String, Object>> empGenderData = reportService.getEmpGenderData();
        return Result.success(empGenderData);
    }

    //班级人数统计
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        ClazzCount clazzCount = reportService.getStudentCountData();
        return Result.success(clazzCount);

    }

    //学员学历统计
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        List<Map<String,Object>> studentDegreeData = reportService.getStudentDegreeData();
        return Result.success(studentDegreeData);
    }
}
