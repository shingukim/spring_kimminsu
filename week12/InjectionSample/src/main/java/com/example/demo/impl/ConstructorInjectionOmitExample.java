package com.example.demo.impl;

import com.example.demo.InjectionSampleApplication;

import com.example.demo.example.Example;

//@Component
public class ConstructorInjectionOmitExample implements Example {

    /** 필드 */
    private final InjectionSampleApplication.SomeService someService;

    /** 생성자 주입 (@Autowired 생략) */
    public ConstructorInjectionOmitExample(InjectionSampleApplication.SomeService someService) {
        this.someService = someService;
    }

    /** 실행 */
    public void run() {
        someService.doService();
    }
}
