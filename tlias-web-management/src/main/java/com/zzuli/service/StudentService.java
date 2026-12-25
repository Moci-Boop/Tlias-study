package com.zzuli.service;

import com.zzuli.pojo.PageResult;
import com.zzuli.pojo.Student;
import com.zzuli.pojo.StudentQueryParam;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void insert(Student student);

    Student selectByPrimaryKey(Integer id);

    void updateByPrimaryKeySelective(Student student);

    void deleteByPrimaryKey(Integer[] ids);

    void updateViolation(Integer id, Integer score);
}
