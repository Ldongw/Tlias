package don.exception;

import don.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出错：",e);
        return Result.error("出错了，请联系管理员");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("程序出错啦~", e);
        String message = e.getMessage();
        String errMsg = message.substring(message.indexOf("Duplicate entry"));
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + " 己存在");
    }
    @ExceptionHandler
    public Result handleDataIntegrityViolationException(DataIntegrityViolationException e){
        log.error("程序出错：",e);
        String message = e.getMessage();
        String errMsg = message.substring(message.indexOf("Data truncation"));
        String[] arr = errMsg.split(" ");
        return Result.error(arr[7] + "格式不正确");
    }
}
