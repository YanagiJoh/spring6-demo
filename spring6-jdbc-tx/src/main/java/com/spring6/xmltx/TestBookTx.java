package com.spring6.xmltx;

import com.spring6.xmltx.controller.BookController;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestBookTx {

    @Test
    public void testBuyBook(){

        ApplicationContext context = new ClassPathXmlApplicationContext("beans-xml.xml");
        BookController bookController = context.getBean(BookController.class);
        bookController.buyBook(1,1);
    }

}
