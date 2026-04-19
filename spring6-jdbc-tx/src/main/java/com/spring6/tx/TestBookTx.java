package com.spring6.tx;

import com.spring6.tx.controller.BookController;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

public class TestBookTx {

    @Test
    public void testBuyBook(){

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        BookController bookController = context.getBean(BookController.class);
        //bookController.buyBook(1,1);
        Integer[] bookIds = {1,2};
        bookController.checkout(bookIds,1);
    }

}
