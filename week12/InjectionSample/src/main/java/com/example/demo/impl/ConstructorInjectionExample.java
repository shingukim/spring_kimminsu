package com.example.demo.impl;

import com.example.demo.InjectionSampleApplication;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.example.Example;

//@Component
public class ConstructorInjectionExample implements Example {

    /** 필드 */
    private final InjectionSampleApplication.SomeService someService;

    /** 생성자 주입 */
    @Autowired
    public ConstructorInjectionExample(InjectionSampleApplication.SomeService someService) {
        this.someService = someService;
    }

    /** 실행 */
    public void run() {
        someService.doService();
    }
}
