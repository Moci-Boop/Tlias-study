package com.zzuli.service.iml;

import com.zzuli.mapper.EmpMapper;
import com.zzuli.mapper.StudentMapper;
import com.zzuli.pojo.ClazzCount;
import com.zzuli.pojo.JobOption;
import com.zzuli.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportServiceIml implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String, Object>> empJobData = empMapper.getEmpJobData();
        List<String> jobList = empJobData.stream().map(item -> item.get("pos").toString()).collect(Collectors.toList());
        List<Object> dataList = empJobData.stream().map(item ->  item.get("num")).collect(Collectors.toList());
        return new JobOption(jobList, dataList);

    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        List<Map<String, Object>> empGenderData = empMapper.getEmpGenderData();
        return empGenderData;
    }

    @Override
    public ClazzCount getStudentCountData() {
        List<Map<String, Object>> studentCountData = studentMapper.getStudentCountData();
        return new ClazzCount(studentCountData.stream().map(item -> item.get("clazz").toString()).collect(Collectors.toList()),
                studentCountData.stream().map(item -> item.get("num")).collect(Collectors.toList()));
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        List<Map<String, Object>> studentDegreeData = studentMapper.getStudentDegreeData();
        return studentDegreeData;
    }
}
