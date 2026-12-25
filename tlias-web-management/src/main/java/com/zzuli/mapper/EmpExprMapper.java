package com.zzuli.mapper;

import com.zzuli.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

//员工经历
@Mapper
public interface EmpExprMapper {
    //新增员工工作经历
    void insertBatch(List<EmpExpr> exprList);

    void deleteBatch(List<Integer> ids);
}
