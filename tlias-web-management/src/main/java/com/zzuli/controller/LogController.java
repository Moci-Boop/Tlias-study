package com.zzuli.controller;

import com.zzuli.pojo.LogQueryParam;
import com.zzuli.pojo.OperateLog;
import com.zzuli.pojo.PageResult;
import com.zzuli.pojo.Result;
import com.zzuli.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/log/page")
@RestController
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping
    public Result logPage(LogQueryParam logQueryParam){
        PageResult<OperateLog> pageResult = logService.logPage(logQueryParam);
        return Result.success(pageResult);
    }
}
