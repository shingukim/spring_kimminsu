package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.example.Example;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class InjectionSampleApplication {

    /** 시작 */
    public static void main(String[] args) {
        SpringApplication.run(InjectionSampleApplication.class, args)
                .getBean(InjectionSampleApplication.class).exe();
    }

    /** DI */
    @Autowired
    private Example example;

    /** 실행 */
    private void exe() {
        example.run();
    }

    @Component
    public static class SomeService {

        /** 서비스 처리 */
        public void doService() {
            System.out.println("어떤 서비스");
        }
    }
}
