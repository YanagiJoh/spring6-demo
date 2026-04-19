package com.spring6.tx.service;

public interface CheckOutService {

    void checkout(Integer[] bookIds, Integer userId);
}
