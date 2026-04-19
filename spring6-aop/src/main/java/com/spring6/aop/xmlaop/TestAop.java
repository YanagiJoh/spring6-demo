package com.spring6.aop.xmlaop;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestAop {

    @Test
    public void testAdd(){

        ApplicationContext context = new ClassPathXmlApplicationContext("beanaop.xml");
        Caculator caculator = context.getBean(Caculator.class);
        caculator.add(2,3);
    }
}
