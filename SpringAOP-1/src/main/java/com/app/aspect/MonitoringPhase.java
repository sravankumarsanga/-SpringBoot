package com.app.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MonitoringPhase {

	@Pointcut("execution(* com.app.service.*.*(..))")
	public void serviceMethods() {
	}

	@Before("serviceMethods()")
	public void beforeMethod(JoinPoint joinpoint) {
		System.out.println("StaredTime" + System.currentTimeMillis());
		System.out.println("BeforeMethod" + joinpoint.getSignature().getName());
	}

	@After("serviceMethods()")
	public void afterMethod(JoinPoint joinpoint) {
		System.out.println("AfterMethod" + joinpoint.getSignature().getName());
		System.out.println(" EndedTime" + System.currentTimeMillis());
	}

	@AfterThrowing(pointcut = "serviceMethods()", throwing = "e")
	public void afterExceptionMethod(JoinPoint joinpoint, Throwable e) {
		System.out.println("Exception occurred in method: " + joinpoint.getSignature().getName());
		System.out.println("Exception: " + e.getMessage());
	}

	@AfterReturning(pointcut = "serviceMethods()", returning = "result")
	public void afterReturningMethod(JoinPoint joinpoint, Object result) {
		System.out.println("After returning successfully from method: " + joinpoint.getSignature().getName());
		System.out.println("Returned value: " + result);
	}

}
