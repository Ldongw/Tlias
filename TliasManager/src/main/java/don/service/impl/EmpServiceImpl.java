package don.service.impl;

import com.aliyuncs.exceptions.ClientException;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import don.mapper.EmpExprMapper;
import don.mapper.EmpMapper;
import don.pojo.*;
import don.service.EmpLogService;
import don.service.EmpService;
import don.utils.AliyunOSSOperator;
import don.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        List<Emp> list = empMapper.list(empQueryParam);
        Page<Emp> p = (Page<Emp>) list;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void save(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            List<EmpExpr> exprList = emp.getExprList();
            if (exprList != null && !exprList.isEmpty()) {
                exprList.forEach(
                        empExpr -> empExpr.setEmpId(emp.getId())
                );
                empExprMapper.insertBatch(exprList);
            }
        }finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工" + emp);
            empLogService.insertLog(empLog);
        }
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void delete(Integer[] ids) throws ClientException {
        List<String> urls = empMapper.queryUrlById(ids);
        try {
            aliyunOSSOperator.delete(urls);
        } catch (Exception e) {
            log.error("图片/文件可能不存在");
        }
        empMapper.delete(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        Emp emp = empMapper.getInfo(id);
        emp.setExprList(empExprMapper.getInfoById(id));
        return emp;
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        empExprMapper.deleteByEmpIds(new Integer[]{emp.getId()});

        List<EmpExpr> exprList = emp.getExprList();

        if(!exprList.isEmpty()){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LogInfo login(Emp emp) {
        Emp e = empMapper.SelectByUsernameAndPassword(emp);
        if(e != null){
            log.info("登录成功，员工：{}",emp);

            Map<String, Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username", e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);


            return new LogInfo(emp.getId(),emp.getUsername(),emp.getName(),jwt);
        }
        return null;
    }
}
