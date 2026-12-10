package tn.esprit.hamzamraihi4iet_i4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Pointcut("execution(* tn.esprit.hamzamraihi4iet_i4.Services..*.*(..))")
    public void coucheService() {
    }

    @Around("coucheService()")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = pjp.getSignature().toShortString();
            log.info("[Hamza Mraihi] [PERF] {} execute en {} ms", methode, duree);
            if (duree > SEUIL_MS) {
                log.warn("[Hamza Mraihi] [PERF] Methode lente : {} a pris {} ms (seuil = {} ms)", methode, duree, SEUIL_MS);
            }
        }
    }
}