package don.controller;

import don.pojo.Result;
import don.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    /* 本地上传（已弃用）
    @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收参数：{},{},{}",name,age,file);
        String originalFilename = file.getOriginalFilename();
        file.transferTo(new File("C:\\Users\\A\\IdeaProjects\\WEB\\TliasManager\\src\\main\\resources\\file\\" + UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."))));
        return Result.success();
    }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws Exception {
        if(image == null)
            return Result.error("file为空");
        log.info("上传文件：{}", image.getOriginalFilename());
        String url = aliyunOSSOperator.upload(image.getBytes(), image.getOriginalFilename());
        log.info("文件url：{}",url);
        return Result.success(url);
    }
}
