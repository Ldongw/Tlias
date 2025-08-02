package don.controller;

import com.aliyuncs.exceptions.ClientException;
import don.anno.Log;
import don.pojo.Emp;
import don.pojo.EmpQueryParam;
import don.pojo.PageResult;
import don.pojo.Result;
import don.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    //分页查询(弃用）
    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,@RequestParam(defaultValue = "10")  Integer pageSize){
        log.info("分页查询:{},{}", page, pageSize);
        return Result.success(empService.page(page,pageSize));
    }*/
    //动态条件查询
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("条件分页查询：{}",empQueryParam);
        return Result.success(empService.page(empQueryParam));
    }

    @Log
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工：{}",emp);
        empService.save(emp);
        return Result.success();
    }

    @Log
    @DeleteMapping
    public Result delete(@RequestParam Integer[] ids) throws ClientException {
        log.info("删除员工：{}", Arrays.toString(ids));
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result gerInfo(@PathVariable Integer id){
        log.info("根据ID查询员工信息：{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工：{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
