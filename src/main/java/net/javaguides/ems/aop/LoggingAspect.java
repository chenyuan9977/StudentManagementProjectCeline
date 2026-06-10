package net.javaguides.ems.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // 拦截 EmployeeServiceImpl 中的所有方法
    @Before("execution(* net.javaguides.ems.service.impl.EmployeeServiceImpl.*(..))")
    public void logBefore() {
        System.out.println(">>> 拦截到了！Service 方法即将执行...");
    }
}
