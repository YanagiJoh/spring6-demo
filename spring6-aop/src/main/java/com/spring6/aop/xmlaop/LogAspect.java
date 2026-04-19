package com.spring6.aop.xmlaop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class LogAspect {

    public void beforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("Logger-->前置通知，方法名称: " + methodName + "，参数: " + Arrays.toString(args));
    }

    public void afterMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Logger-->后置通知，方法名称: " + methodName);
    }

    public void afterReturningMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Logger-->返回通知，方法名称: " + methodName + "，返回结果: " + result);
    }

    public void afterThrowingMethod(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Logger-->通知，方法名称: " + methodName + "，异常信息: " + ex);
    }

    public Object aroundMethod(ProceedingJoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        String argString = Arrays.toString(args);
        Object result = null;
        try {
            System.out.println("环绕执行==目标方法之前执行");
            result = joinPoint.proceed();
            System.out.println("环绕执行==目标方法返回值之后执行");
        } catch (Throwable e) {
            e.printStackTrace();
            System.out.println("环绕执行==目标方法出现异常执行");
        } finally {
            System.out.println("环绕执行==目标方法执行完毕执行");
        }

        return result;
    }

    @Pointcut(value = "execution(* com.spring6.aop.xmlaop.CaculatorImpl.*(..))")
    public void pointcut(){

    }

}
