package com.zzuli.service;

import com.zzuli.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteDept(Integer id);

    void addDept(Dept dept);

    Dept getDeptById(Integer id);

    void updateDept(Dept dept);
}
