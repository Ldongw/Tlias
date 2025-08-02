package don.controller;

import don.anno.Log;
import don.pojo.Clazz;
import don.pojo.ClazzQueryParam;
import don.pojo.Result;
import don.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){

        log.info("分页查询参数：{}",clazzQueryParam);
        return Result.success(clazzService.page(clazzQueryParam));
    }

    @Log
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级：{}",id);
        clazzService.delete(id);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result insert(@RequestBody Clazz clazz){
        log.info("添加班级");
        clazzService.insert(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")//这里select方法会和list方法冲突，采用正则限定为数字也没用
    //虽然报错但是正常工作，忽略
    public Result select(@PathVariable Integer id){
        log.info("查询班级：{}",id);
        return Result.success(clazzService.select(id));
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级：{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        return Result.success(clazzService.list());
    }

}
