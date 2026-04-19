package com.springcode;

public class User {

    private String name;
    private Person person;

    public User(){
        System.out.println("无参数构造执行了......");
    }
    public void add(){
        System.out.println("add......");
    }

    static void main(String[] args) {
        User user = new User();
        user.add();
    }

}
