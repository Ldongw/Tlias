package don.mapper;

import don.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> page();

    void delete(Integer[] ids);

    void insert(Student student);

    Student select(Integer id);

    void update(Student student);

    List<Map<String, Object>> countStudentDegreeData();

    List<Map<String, Object>> countStudentCountData();
}
