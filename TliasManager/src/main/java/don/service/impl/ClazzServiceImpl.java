package don.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import don.mapper.ClazzMapper;
import don.pojo.Clazz;
import don.pojo.ClazzQueryParam;
import don.pojo.PageResult;
import don.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Override
    public PageResult page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzes = clazzMapper.page(clazzQueryParam);
        Page<Clazz> p = (Page<Clazz>) clazzes;
        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Override
    public void delete(Integer id) {
        clazzMapper.delete(id);
    }

    @Override
    public void insert(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz select(Integer id) {
        return clazzMapper.select(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> list() {
        return clazzMapper.page(new ClazzQueryParam(1,Integer.MAX_VALUE,null,null,null));
    }
}
