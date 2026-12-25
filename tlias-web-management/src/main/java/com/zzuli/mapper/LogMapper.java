package com.zzuli.mapper;

import com.zzuli.pojo.LogQueryParam;
import com.zzuli.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {
    List<OperateLog> selectList(LogQueryParam logQueryParam);
}
