package com.app.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformancePhase {
	
	
	@Around("execution(* com.app.service.*.*(..))")
	public Object aroundAdvice(ProceedingJoinPoint jointpoint) throws Throwable {
	    long started = System.currentTimeMillis();
	    System.out.println("PerformancePhase Started Time: " + started);
	    System.out.println("Before Method: " + jointpoint.getSignature().getName());

	    Object result = null;
	    try {
	        result = jointpoint.proceed(); // proceed with method execution
	        return result;
	    } catch (Throwable e) {
	        System.out.println("Exception in PerformancePhase: " + e.getMessage());
	        throw e; // rethrow so other aspects / main code can catch
	    } finally {
	        long ended = System.currentTimeMillis();
	        System.out.println("PerformancePhase Ended Time: " + ended);
	        System.out.println("After Method: " + jointpoint.getSignature().getName());
	        System.out.println("Execution time: " + (ended - started) + " ms");
	    }
	}


}
