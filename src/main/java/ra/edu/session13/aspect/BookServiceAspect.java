package ra.edu.session13.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class BookServiceAspect {

    @Before("execution(* ra.edu.session13.service.*.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        log.info("Truoc khi thuc thi: {} - Tham so: {}", methodName, Arrays.toString(args));
    }

    @AfterReturning(pointcut = "execution(* ra.edu.session13.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();
        log.info("Sau khi thuc thi thanh cong: {} - Ket qua: {}", methodName, result);
    }

    @AfterThrowing(pointcut = "execution(* ra.edu.session13.service.*.*(..))", throwing = "error")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
        String methodName = joinPoint.getSignature().toShortString();
        log.error("Ngoai le trong: {} - Loi: {}", methodName, error.getMessage());
    }
}