package com.spring6.validator.one;

import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;

public class TestPerson {

    public static void main(String[] args) {

        Person person = new Person();
        person.setName("Yang");
        person.setAge(250);

        DataBinder binder = new DataBinder(person);

        binder.setValidator(new PersonValidator());

        binder.validate();

        BindingResult result = binder.getBindingResult();

        System.out.println(result.getAllErrors());
    }
}
