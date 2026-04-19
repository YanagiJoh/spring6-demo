package com.spring6.tx.controller;

import com.spring6.tx.service.BookService;
import com.spring6.tx.service.CheckOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {

//    @Autowired
//    private BookService bookService;

    @Autowired
    private CheckOutService checkOutService;

//    public void buyBook(Integer bookId,Integer userId){
//        bookService.buyBook(bookId,userId);
//    }

    public void checkout(Integer[] bookIds,Integer userId){
        checkOutService.checkout(bookIds,userId);
    }
}
