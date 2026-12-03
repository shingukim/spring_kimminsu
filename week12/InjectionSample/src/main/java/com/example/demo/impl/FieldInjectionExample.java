package com.example.demo.impl;

import com.example.demo.InjectionSampleApplication;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.example.Example;

//@Component
public class FieldInjectionExample implements Example {

    /** 필드 주입 */
    @Autowired
    private InjectionSampleApplication.SomeService someService;

    /** 실행 */
    @Override
    public void run() {
        someService.doService();
    }
}
