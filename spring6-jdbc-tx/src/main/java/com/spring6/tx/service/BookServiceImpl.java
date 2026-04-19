package com.spring6.tx.service;

import com.spring6.tx.dao.BookDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;
@Transactional(propagation = Propagation.REQUIRES_NEW)
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookDao bookDao;

    //@Transactional(noRollbackFor = ArithmeticException.class)
    public void buyBook(Integer bookId, Integer userId) {

//        try {
//            TimeUnit.SECONDS.sleep(5);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        Integer price =bookDao.getBookPriceByBookId(bookId);
        bookDao.updateStock(bookId);
        bookDao.updateUserBalance(userId,price);
        //System.out.println(1/0);

    }
}
