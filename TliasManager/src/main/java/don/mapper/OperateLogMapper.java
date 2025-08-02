package don.mapper;

import don.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OperateLogMapper {
    @Insert("insert into operate_log(operate_emp_id, operate_time, class_name, method_nam, method_params, return_value, cost_time) " +
            "value (#{operateEmpId},#{operateTime},#{className},#{methodName},#{methodParams},#{returnValue},#{costTime})")
    public abstract void insert(OperateLog operateLog);

    @Select("select * from operate_log")
    public abstract List<OperateLog> page();
}
