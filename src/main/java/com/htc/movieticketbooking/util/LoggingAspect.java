package com.htc.movieticketbooking.util;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	private Logger log = Logger.getLogger(LoggingAspect.class.toString());
//com.htc.movieticketbooking.serviceimpl
	@Before(value = "execution(* com.htc.movieticketbooking.serviceimpl.*.*(..))")
	public void logStatementBefore(JoinPoint joinPoint) {
		log.info("Calling method " + joinPoint.getSignature().getName());
		log.info("Params: " + Arrays.toString(joinPoint.getArgs()));
	}

	@After(value = "execution(* com.htc.movieticketbooking.serviceimpl.*.*(..))")
	public void logStatementAfter(JoinPoint joinPoint) {
		log.info("Called method" + joinPoint.getSignature().getName());
		log.info("Params: " + Arrays.toString(joinPoint.getArgs()));
	}

	@AfterReturning(value = "execution(* com.htc.movieticketbooking.serviceimpl.*.*(..))", returning = "retVal")
	public void logStatementAfterReturning(JoinPoint joinPoint, Object retVal) {
		log.info("After returning {}" + retVal.toString());
	}

	@Around(value = "execution(* com.htc.movieticketbooking.serviceimpl.*.*(..))")
	public Object timeTracker(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
		long startTime = System.currentTimeMillis();
		Object object = proceedingJoinPoint.proceed();
		long timeTaken = System.currentTimeMillis() - startTime;
		log.log(Level.INFO, "Time taken by {} is {}", new Object[] { proceedingJoinPoint, timeTaken });
		return object;
	}

}