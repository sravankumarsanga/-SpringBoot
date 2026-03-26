package com.app.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class MonitoringPhase {
	
	@Pointcut("execution(* com.app.service.*.*(..)")
	public void serviceMethods()
	{}
	
	@Before("serviceMethods")
	public void beforeMethod(JoinPoint joinpoint)
	{
		System.out.println("BeforeMethod"+joinpoint.getSignature().getName());
	}

	@After("serviceMethods")
	public void afterMethod(JoinPoint joinpoint)
	{
		System.out.println("AfterMethod"+joinpoint.getSignature().getName());
	}


	@AfterThrowing("serviceMethods")
	public void AfterExceptionMethod(JoinPoint joinpoint)
	{
	
		System.out.println("Exception occur in Method"+joinpoint.getSignature().getName());
//			System.out.println("Exceptiomm"+e.toString());
	}


	@AfterReturning("serviceMethods")
	public void afterReturningMethod(JoinPoint joinpoint)
	{
		System.out.println("After returning success Method"+joinpoint.getSignature().getName());
	}
	
	
}
