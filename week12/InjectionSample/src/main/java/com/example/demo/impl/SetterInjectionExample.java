package com.example.demo.impl;

import com.example.demo.InjectionSampleApplication;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.example.Example;

//@Component
public class SetterInjectionExample implements Example {

    /** 필드 */
    private InjectionSampleApplication.SomeService someService;

    /** 세터 주입 */
    @Autowired
    public void setSomeService(InjectionSampleApplication.SomeService someService) {
        this.someService = someService;
    }

    /** 실행 */
    public void run() {
        someService.doService();
    }
}
