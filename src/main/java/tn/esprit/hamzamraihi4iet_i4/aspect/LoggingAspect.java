package tn.esprit.hamzamraihi4iet_i4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {
    @Pointcut("execution(* tn.esprit.hamzamraihi4iet_i4..*ServiceImpl.*(..))")
public void coucheService(){
    }
    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint){
        log.info("[Hamza Mraihi] >> Appel de {}() avec arguments = {}",
                 joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }
    @After("coucheService()")
    public void logSortie(JoinPoint joinPoint) {
        log.info("[Hamza Mraihi] << Fin de l'execution de {}()", joinPoint.getSignature().getName());
    }
}
