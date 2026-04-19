package com.spring6.iocxml.scope;

import com.spring6.iocxml.dimap.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestOrders {


    public static void main() {

        ApplicationContext context = new ClassPathXmlApplicationContext("bean-scope.xml");

        Orders orders = context.getBean("orders", Orders.class);
        System.out.println(orders);

        Orders orders1 = context.getBean("orders", Orders.class);
        System.out.println(orders1);

    }

}
