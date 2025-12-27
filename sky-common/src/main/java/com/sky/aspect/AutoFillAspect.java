package com.sky.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

/**
 * 自定义切面
 */
@Slf4j
@Aspect
@Component
public class AutoFillAspect {
    /**
     * 切入点
     */
    @Pointcut("execution(*com.sky.mapper.*.*(..))&&@@annotation(com.sky.annotation.AutoFill")
    public void autoFillPointcut() {
    }

    /**
     * 前置通知，进行公共字段的赋值
     */
    //TODO
    @Before("autoFillPointCut()")
    public void autoFillBefore() {
        log.info("开始进行公共字段填充");
        //获取到当前被拦截器的方法上的数据库操作类型
        jointPoint.getSignature();
        //获取当前被拦截的方法的参数--实体对象
        //准备赋值的数据
        //根据当前的数据库操作类型进行不同的赋值操作
    }
}