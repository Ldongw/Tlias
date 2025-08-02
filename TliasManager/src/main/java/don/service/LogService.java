package don.service;

import com.github.pagehelper.PageHelper;
import don.pojo.OperateLog;
import don.pojo.PageResult;

public interface LogService {

    PageResult page(Integer page, Integer pageSize);
}
