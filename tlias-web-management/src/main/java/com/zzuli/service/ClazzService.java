package com.zzuli.service;

import com.zzuli.pojo.Clazz;
import com.zzuli.pojo.ClazzQueryParam;
import com.zzuli.pojo.Emp;
import com.zzuli.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    List<Emp> getMasterList();

    void addClazz(Clazz clazz);

    Clazz getClazzById(Integer id);

    void updateClazz(Clazz clazz);

    void deleteClazz(Integer id);

    List<Clazz> getClazzList();
}
