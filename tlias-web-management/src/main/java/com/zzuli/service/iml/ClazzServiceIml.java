package com.zzuli.service.iml;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzuli.exception.DeleteException;
import com.zzuli.mapper.ClazzMapper;
import com.zzuli.mapper.StudentMapper;
import com.zzuli.pojo.Clazz;
import com.zzuli.pojo.ClazzQueryParam;
import com.zzuli.pojo.Emp;
import com.zzuli.pojo.PageResult;
import com.zzuli.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceIml implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        Page<Clazz> page = (Page<Clazz>) clazzList;
        return new PageResult<Clazz>(page.getTotal(), page.getResult());
    }

    @Override
    public List<Emp> getMasterList() {
        List<Emp> empList = clazzMapper.getMasterList();
        return empList;
    }

    @Override
    public void addClazz(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getClazzById(Integer id) {
        Clazz clazz = clazzMapper.selectByPrimaryKey(id);
        return clazz;
    }

    @Override
    public void updateClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateByPrimaryKeySelective(clazz);
    }

    @Override
    public void deleteClazz(Integer id) {
        //检查班级下是否有学生
        int count = studentMapper.countByClazzId(id);
        if(count > 0){
            throw new DeleteException("该班级下有学生，不能直接删除。");
        }
        clazzMapper.deleteByPrimaryKey(id);
    }

    @Override
    public List<Clazz> getClazzList() {
        List<Clazz> clazzList = clazzMapper.getClazzList();
        return clazzList;
    }
}
