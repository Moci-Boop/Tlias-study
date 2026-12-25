package com.zzuli.mapper;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.PageResult;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//员工信息
@Mapper
public interface EmpMapper {
//原始分页查询
    /*@Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    public long count();

    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.entry_date desc limit #{start},#{pageSize}")
    public List<Emp> list(Integer start, Integer pageSize);*/

//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id" +
//            "where e.name like concat('%',#{name},'%') and e.gender = #{gender} and e.entry_date between #{begin} and #{end}" +
//            " order by e.entry_date desc")
    public List<Emp> list(EmpQueryParam empQueryParam);

    //新增员工
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    void deleteBatch(List<Integer> ids);

    Emp selectByPrimaryKey(Integer id);

    void updateById(Emp emp);

    List<Map<String, Object>> getEmpJobData();

    List<Map<String,Object>> getEmpGenderData();


    int countByDeptId(Integer id);

    Emp selectByUsernamePassword(Emp emp);
}
