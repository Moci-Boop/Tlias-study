package com.zzuli.controller;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.PageResult;
import com.zzuli.pojo.Result;
import com.zzuli.service.ClazzService;
import com.zzuli.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    //设置默认参数
    public Result getEmpList(EmpQueryParam empQueryParam) {
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    //新增员工
    @PostMapping
    public Result addEmp(@RequestBody Emp emp) {
        empService.addEmp(emp);
        return Result.success();
    }

    //删除员工
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        empService.deleteBatch(ids);
        return Result.success();
    }

    //根据id查询员工信息
    @GetMapping("/{id}")
    public Result getEmpById(@PathVariable Integer id){
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    //修改员工信息
    @PutMapping
    public Result update(@RequestBody Emp emp){
        empService.updateEmp(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getMasterList() {
        List<Emp> empList = clazzService.getMasterList();
        return Result.success(empList);
    }
}