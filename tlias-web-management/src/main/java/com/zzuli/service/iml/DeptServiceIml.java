package com.zzuli.service.iml;

import com.zzuli.mapper.DeptMapper;
import com.zzuli.mapper.EmpMapper;
import com.zzuli.pojo.Dept;
import com.zzuli.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceIml implements DeptService{

    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;

    public List<Dept> findAll() {
        return deptMapper.selectAll();
    }

    @Override
    public void deleteDept(Integer id) {
        //检查该部门是否有员工
        int count = empMapper.countByDeptId(id);
        if(count > 0){
            throw new IllegalArgumentException("该部门下有员工，不能删除");
        }
        deptMapper.deleteById(id);
    }

    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }

    @Override
    public Dept getDeptById(Integer id) {
        return deptMapper.getById(id);
    }

    @Override
    public void updateDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
    }
}
