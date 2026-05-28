package com.btvn.ss12ex1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);


    @Before("execution(* com.btvn.ss12ex1.controller.BookController.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info(">>> [AOP Before] Kích hoạt method: {} | Tham số đầu vào: {}", methodName, args);
    }


    @AfterReturning(
            pointcut = "execution(* com.btvn.ss12ex1.service.BookService.*(..))",
            returning = "result"
    )
    public void logAfterReturningService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("<<< [AOP AfterReturning] Method: {} đã hoàn thành | Kết quả trả về: {}", methodName, result);
    }


    @Around("execution(* com.btvn.ss12ex1.controller.BookController.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long start = System.currentTimeMillis();

        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;
        logger.info("=== [AOP Around] Method: {} thực thi mất {} ms ===", methodName, executionTime);

        return proceed;
    }
}