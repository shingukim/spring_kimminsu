package com.example.demo.aop;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Result;

// 서비스 메서드 앞뒤에 "기록 남기기"를 끼워 넣습니다
@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.example.demo.service.*.*(..))")
    public Object writeLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("===== 시작 : " + joinPoint.getSignature().getName() + " =====");
        System.out.println(" 받은 값   : " + Arrays.toString(joinPoint.getArgs()));

        Object value = joinPoint.proceed();   // 진짜 서비스 메서드 실행

        if (value instanceof Result) {
            System.out.println(" 돌려준 값 : " + ((Result) value).getMessage());
        }
        System.out.println(" 걸린 시간 : " + (System.currentTimeMillis() - start) + "ms");
        return value;
    }
}
