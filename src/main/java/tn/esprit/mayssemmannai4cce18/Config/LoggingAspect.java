package tn.esprit.mayssemmannai4cce18.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import java.util.Arrays;
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* tn.esprit.mayssemmannai4cce18.Services.Impls..*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint){
        log.info(">> Appel de {}.{} avec les arguments : {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));

    }

    @After("coucheService()")
    public void logSortie(JoinPoint joinPoint) {
        log.info("<< Fin de {}", joinPoint.getSignature().getName());
    }

}
