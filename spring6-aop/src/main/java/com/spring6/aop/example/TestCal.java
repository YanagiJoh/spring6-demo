package com.spring6.aop.example;

public class TestCal {

    public static void main() {

        ProxyFactory proxyFactory = new ProxyFactory(new CaculatorImpl());
        Caculator proxy = (Caculator) proxyFactory.getProxy();
        //proxy.add(1,2);
        proxy.mul(2,4);
    }
}
