package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

// 숫자 카드에 보여 줄 계산 결과
@Data
@AllArgsConstructor
public class Summary {
    private int total;   // 전체
    private int doing;   // 진행 중
    private int done;    // 완료
    private int late;    // 기한 지남
    private int rate;    // 완료율(%)
}
