package cn.pug.spring.debug.aspect;

//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.stereotype.Component;
//
//@Aspect
//@Component
public class MyAspect {
//    @Pointcut("execution(* cn.pug.spring.debug.component.*(..))")
    public void pointcut() {

    }


//    @Before("pointcut()")
    public void before() {
        System.out.println("before");
    }
}
