package com.spring6.aop.example;

public class CalculatorStaticProxy implements Caculator {

    private Caculator caculator;

    public CalculatorStaticProxy(Caculator caculator) {
        this.caculator = caculator;
    }

    @Override
    public int add(int i, int j) {

        System.out.println("[日志] add 方法开始了，参数是：" + i + "," + j);

        int addResult = caculator.add(i, j);

        System.out.println("[日志] add 方法结束了，结果是：" + addResult);

        return addResult;
    }

    @Override
    public int sub(int i, int j) {

        System.out.println("[日志] sub 方法开始了，参数是：" + i + "," + j);

        int subResult = caculator.sub(i, j);

        System.out.println("[日志] sub 方法结束了，结果是：" + subResult);

        return subResult;
    }

    @Override
    public int mul(int i, int j){

        System.out.println("[日志] mul 方法开始了，参数是：" + i + "," + j);

        int mulResult = caculator.mul(i, j);

        System.out.println("[日志] mul 方法结束了，结果是：" + mulResult);

        return mulResult;
    }

    @Override
    public int div(int i, int j) {

        System.out.println("[日志] div 方法开始了，参数是：" + i + "," + j);

        int divResult = caculator.div(i, j);

        System.out.println("[日志] div 方法结束了，结果是：" + divResult);

        return divResult;
    }
}
