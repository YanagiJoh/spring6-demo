package com.spring6.reflect;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class TestCar {

    @Test
    public void test01() throws Exception{

        Class clazz1 = Car.class;

        Class clazz2 = new Car().getClass();

        Class clazz3 = Class.forName("com.spring6.reflect.Car");

        Car car = (Car)clazz3.getDeclaredConstructor().newInstance();
        System.out.println(car);

    }

    @Test
    public void test02() throws Exception{

        Class clazz = Car.class;

        Constructor[] constructors = clazz.getDeclaredConstructors();
        for(Constructor c:constructors){
            System.out.println("方法名称: " + c.getName() + " 参数个数: " +  c.getParameterCount());
        }

//        Constructor c1 = clazz.getConstructor(String.class, int.class, String.class);
//        Car car1 = (Car) c1.newInstance("Benz", 10, "black");
//
//        System.out.println(car1);

        Constructor c2 = clazz.getDeclaredConstructor(String.class, int.class, String.class);
        c2.setAccessible(true);
        Car car2 = (Car) c2.newInstance("BMW", 5, "white");

        System.out.println(car2);

    }

    @Test
    public void test03() throws Exception{

        Class clazz = Car.class;
        Car car = (Car)clazz.getDeclaredConstructor().newInstance();
        //Field[] fields = clazz.getFields();

        Field[] fields = clazz.getDeclaredFields();
        for(Field field:fields){

            if("name".equals(field.getName())){
                field.setAccessible(true);
                field.set(car,"Porshe");
            }

            System.out.println( field.getName());
            System.out.println(car);
        }

    }

    @Test
    public void test04() throws Exception{

        Car car = new Car("Benz",10,"black");
        Class clazz = car.getClass();

        Method[] methods = clazz.getMethods();
        for (Method m1 : methods) {
            if("toString".equals(m1.getName())){
                String invoke = (String) m1.invoke(car);
                System.out.println("toString执行了： " + invoke);
            }
        }

        Method[] methodsAll = clazz.getDeclaredMethods();
        for (Method m : methodsAll) {
            if("run".equals(m.getName())){
                m.setAccessible(true);
                m.invoke(car);
            }
        }

    }
}
