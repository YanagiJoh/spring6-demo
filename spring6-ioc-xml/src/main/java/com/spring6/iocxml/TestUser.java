package com.spring6.iocxml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestUser {

    static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");

        User user1 = (User) context.getBean("user");
        System.out.println("根据id获取bean:" + user1);

        User user2 = context.getBean(User.class);
        System.out.println("根据类型获取bean:" + user2);

        User user3 = context.getBean("user",User.class);
        System.out.println("根据id和类型获取bean:" + user3);

    }
}
