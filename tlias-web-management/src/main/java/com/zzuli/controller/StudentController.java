package com.zzuli.controller;

import com.zzuli.pojo.PageResult;
import com.zzuli.pojo.Result;
import com.zzuli.pojo.Student;
import com.zzuli.pojo.StudentQueryParam;
import com.zzuli.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result getStudentList(StudentQueryParam studentQueryParam) {
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result addStudent(@RequestBody Student student) {
        studentService.insert(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id) {
        Student student = studentService.selectByPrimaryKey(id);
        return Result.success(student);
    }

    //修改学生信息
    @PutMapping
    public Result updateStudent(@RequestBody Student student) {
        studentService.updateByPrimaryKeySelective(student);
        return Result.success();
    }

    //删除学生
    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable Integer[] ids) {
        studentService.deleteByPrimaryKey(ids);
        return Result.success();
    }

    //违纪处理
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        studentService.updateViolation(id, score);
        return Result.success();
    }


}
