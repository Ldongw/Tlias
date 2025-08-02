package don.service;

import don.pojo.Clazz;
import don.pojo.ClazzQueryParam;
import don.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult page(ClazzQueryParam clazzQueryParam);

    void delete(Integer id);

    void insert(Clazz clazz);

    Clazz select(Integer id);

    void update(Clazz clazz);

    List<Clazz> list();
}
