package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

// 업무 한 건을 담는 설계도
@Data
@AllArgsConstructor
public class Task {
    private int id;            // 번호
    private String title;      // 업무명
    private String owner;      // 담당자
    private String due;        // 마감일 (예: 2026-12-03)
    private String priority;   // 우선순위 (높음 · 보통 · 낮음)
    private String status;     // 상태 (진행 · 완료)
}
