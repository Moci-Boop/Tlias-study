package com.zzuli.mapper;

import com.zzuli.pojo.Clazz;
import com.zzuli.pojo.ClazzQueryParam;
import com.zzuli.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    List<Emp> getMasterList();

    void insert(Clazz clazz);

    Clazz selectByPrimaryKey(Integer id);

    void updateByPrimaryKeySelective(Clazz clazz);

    void deleteByPrimaryKey(Integer id);

    List<Clazz> getClazzList();
}
