package don.service;

import don.pojo.PageResult;
import don.pojo.Student;
import don.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult page(StudentQueryParam studentQueryParam);

    void delete(Integer[] id);

    void insert(Student student);

    Student select(Integer id);

    void update(Student student);
}
