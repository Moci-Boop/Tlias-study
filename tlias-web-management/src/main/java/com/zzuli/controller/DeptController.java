package com.zzuli.controller;

import com.zzuli.anno.LogOperation;
import com.zzuli.pojo.Dept;
import com.zzuli.pojo.Result;
import com.zzuli.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result getDeptList() {
//        System.out.println("查询部门全部数据");
        log.info("查询部门全部数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    //删除部门
    @LogOperation
    @DeleteMapping
    public Result deleteDept(@RequestParam("id") Integer id) {
//        System.out.println("删除部门id为: " + id);
        log.info("删除部门id为: {}", id);
        deptService.deleteDept(id);
        return Result.success();
    }

    //添加部门
    @LogOperation
    @PostMapping
    public Result addDept(@RequestBody Dept dept){
//        System.out.println("添加部门数据为: {}", dept);
        log.info("添加部门数据为: {}", dept);
        deptService.addDept(dept);
        return Result.success();
    }

    //更新部门（数据回显）
    @GetMapping("/{id}")
    public Result getDeptById(@PathVariable Integer id) {
//        System.out.println("查询部门id为: " + id);
        log.info("查询部门id为: {}", id);
        Dept dept = deptService.getDeptById(id);
        return Result.success(dept);
    }

    //更新部门（修改数据）
    @LogOperation
    @PutMapping
    public Result updateDept(@RequestBody Dept dept) {
//        System.out.println("更新部门数据为: {}", dept);
        log.info("更新部门数据为: {}", dept);
        deptService.updateDept(dept);
        return Result.success();
    }
}
