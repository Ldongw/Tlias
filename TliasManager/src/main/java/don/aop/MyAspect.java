package don.aop;

import don.anno.Log;
import don.mapper.OperateLogMapper;
import don.pojo.OperateLog;
import don.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class MyAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(don.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        // 创建日志对象
        OperateLog operateLog = new OperateLog();

        // 设置操作时间
        operateLog.setOperateTime(LocalDateTime.now());

        // 设置目标类名和方法名
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        operateLog.setClassName(className);
        operateLog.setMethodName(methodName);

        // 设置方法参数
        String methodParams = Arrays.toString(joinPoint.getArgs());
        operateLog.setMethodParams(methodParams);

        operateLog.setOperateEmpId(CurrentHolder.getCurrentId());

        long startTime = System.currentTimeMillis();
        Object result  = joinPoint.proceed();
        long costTime = System.currentTimeMillis() - startTime;

        operateLog.setCostTime(costTime);

        // 设置返回值
        String returnValue = result == null ? "void" : result.toString();
        operateLog.setReturnValue(returnValue);

        log.info("记录操作日志：{}",operateLog);
        // 保存日志到数据库
        operateLogMapper.insert(operateLog);

        return result;
    }
}
