package com.zzuli.controller;

import com.zzuli.pojo.*;
import com.zzuli.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;
    @GetMapping
    public Result getClazzList(ClazzQueryParam clazzQueryParam) {
        PageResult<Clazz> pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);

    }

    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz) {
        clazzService.addClazz(clazz);
        return Result.success();
    }

    //根据id查询
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id){
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);
    }

    //修改班级
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz){
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    //删除班级
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id){
        clazzService.deleteClazz(id);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getClazzList(){
        List<Clazz> clazzList = clazzService.getClazzList();
        return Result.success(clazzList);
    }
}
