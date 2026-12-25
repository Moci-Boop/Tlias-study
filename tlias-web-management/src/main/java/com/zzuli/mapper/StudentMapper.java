package com.zzuli.mapper;

import com.zzuli.pojo.Student;
import com.zzuli.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    int countByClazzId(Integer id);

    List<Student> selectList(StudentQueryParam studentQueryParam);

    void insert(Student student);

    Student selectByPrimaryKey(Integer id);

    void updateByPrimaryKeySelective(Student student);

    void deleteByPrimaryKey(Integer[] ids);

    void updateViolation(Integer id, Integer score);

    List<Map<String, Object>> getStudentCountData();

    List<Map<String, Object>> getStudentDegreeData();
}
