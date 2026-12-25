package com.zzuli.service;

import com.zzuli.pojo.LogQueryParam;
import com.zzuli.pojo.OperateLog;
import com.zzuli.pojo.PageResult;

public interface LogService {
    PageResult<OperateLog> logPage(LogQueryParam logQueryParam);
}
