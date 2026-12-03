package com.example.demo.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

// 서버가 화면에 돌려주는 "답장" 한 통
@Data
@AllArgsConstructor
public class Result {
    private boolean success;    // 성공했나?
    private String message;     // 화면에 보여 줄 말
    private List<Task> tasks;   // 업무 목록
    private Summary summary;    // 계산 결과
}
