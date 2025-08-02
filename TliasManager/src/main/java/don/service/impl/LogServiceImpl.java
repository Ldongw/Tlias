package don.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import don.mapper.OperateLogMapper;
import don.pojo.OperateLog;
import don.pojo.PageResult;
import don.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageResult<OperateLog> page(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<OperateLog> logList = operateLogMapper.page();
        Page<OperateLog> p = (Page<OperateLog>) logList;
        return new PageResult<OperateLog>(p.getTotal(),p.getResult());
    }
}
