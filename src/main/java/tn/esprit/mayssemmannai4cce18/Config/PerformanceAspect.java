package tn.esprit.mayssemmannai4cce18.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.mayssemmannai4cce18.Services.Impls..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - start;
            log.info("Temps d'exécution de {} : {} ms", joinPoint.getSignature().toShortString(), duration);
            if (duration > 1000) {
                log.warn("La méthode {} dépasse 1000 ms", joinPoint.getSignature().toShortString());
            }
        }
    }

}
