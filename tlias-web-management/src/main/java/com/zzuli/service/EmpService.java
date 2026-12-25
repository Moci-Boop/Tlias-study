package com.zzuli.service;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.LoginInfo;
import com.zzuli.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    //分页查询员工列表
    PageResult<Emp> page(EmpQueryParam empQueryParam);


    //新增员工
    void addEmp(Emp emp);

    void deleteBatch(List<Integer> ids);

    Emp getById(Integer id);

    void updateEmp(Emp emp);

    LoginInfo login(Emp emp);
}
