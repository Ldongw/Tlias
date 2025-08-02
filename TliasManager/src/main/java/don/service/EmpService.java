package don.service;

import com.aliyuncs.exceptions.ClientException;
import don.pojo.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

    public PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(Integer[] ids) throws ClientException;

    Emp getInfo(Integer id);

    void update(Emp emp);

    LogInfo login(Emp emp);
}


