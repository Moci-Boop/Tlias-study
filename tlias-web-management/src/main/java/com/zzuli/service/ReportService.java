package com.zzuli.service;

import com.zzuli.pojo.ClazzCount;
import com.zzuli.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String,Object>> getEmpGenderData();

    ClazzCount getStudentCountData();

    List<Map<String, Object>> getStudentDegreeData();
}
