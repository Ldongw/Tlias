package don.service;

import don.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    Dept selectById(Integer id);

    void modify(Dept dept);
}
