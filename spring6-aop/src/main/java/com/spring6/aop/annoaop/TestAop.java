package com.spring6.aop.annoaop;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestAop {

    @Test
    public void testAdd(){

        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
        Caculator caculator = context.getBean(Caculator.class);
        caculator.add(2,3);
    }
}
