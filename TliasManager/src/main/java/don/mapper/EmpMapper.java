package don.mapper;

import don.pojo.Emp;
import don.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Mapper
public interface EmpMapper {
/*
    已弃用
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{start},#{pageSize}")
    public List<Emp> list(Integer start,Integer pageSize);

    @Select("select count(*) from emp;")
    public Long count();*/
    /*@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc")*/

   /* @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id where e.name like '%#{name}%' and gender = #{gender} between #{startTime} and #{endTime} order by update_time desc")
    public List<Emp> conditionSelect(String name, int gender, LocalDateTime startTime,LocalDateTime endTime);
*/
    List<String> queryUrlById(Integer[] ids);

    List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Emp emp);

    void delete(Integer[] ids);

    Emp getInfo(Integer id);

    void updateById(Emp emp);

    List<Map<String, Object>> countEmpJobData();

    List<Map<String, Object>> countEmpGenderData();

    Emp SelectByUsernameAndPassword(Emp emp);
}
