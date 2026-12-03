package com.example.demo.example.impl;

import com.example.demo.InjectionSampleApplication;

import com.example.demo.example.Example;

import lombok.RequiredArgsConstructor;

//@Component
@RequiredArgsConstructor
public class ConstructorInjectionOmitLombokExample
        implements Example {

    /** 필드 */
    private final InjectionSampleApplication.SomeService someService;

    // 생성자 생략 가능

    /** 실행 */
    public void run() {
        someService.doService();
    }
}
