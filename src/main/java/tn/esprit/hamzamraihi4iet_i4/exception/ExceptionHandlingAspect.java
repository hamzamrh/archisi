package tn.esprit.hamzamraihi4iet_i4.exception;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @Pointcut("execution(* tn.esprit.hamzamraihi4iet_i4.Services..*.*(..))")
    public void coucheService() {
    }

    @AfterThrowing(pointcut = "coucheService()", throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.error("[Hamza Mraihi] !! Exception dans {} : {} - {}",
                joinPoint.getSignature().toShortString(),
                ex.getClass().getSimpleName(),
                ex.getMessage());
    }
}