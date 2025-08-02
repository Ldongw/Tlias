package don.controller;

import don.anno.Log;
import don.pojo.Result;
import don.pojo.Student;
import don.pojo.StudentQueryParam;
import don.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("学生分页查询：{}",studentQueryParam);
        return Result.success(studentService.page(studentQueryParam));
    }

    @Log
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable Integer[] ids){
        log.info("删除学员：{}", Arrays.toString(ids));
        studentService.delete(ids);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result insert(@RequestBody Student student){
        log.info("添加学员：{}",student);
        studentService.insert(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result select(@PathVariable Integer id){
        log.info("查询ID：{}",id);
        return Result.success(studentService.select(id));
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学生：{}",student);
        studentService.update(student);
        return Result.success();
    }

    @Log
    @PutMapping("/violation/{id}/{score}")
    public Result violate(@PathVariable Integer id,@PathVariable Integer score){
        Student student = studentService.select(id);
        student.setScore(student.getScore() - score);
        student.setViolationCount(student.getViolationCount() + 1);
        student.setViolationScore(student.getViolationScore() + score);
        studentService.update(student);
        return Result.success();
    }

}
