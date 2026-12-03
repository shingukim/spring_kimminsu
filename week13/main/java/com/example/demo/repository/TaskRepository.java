package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Task;

// 창고가 지켜야 할 약속(인터페이스)
public interface TaskRepository {

    // 모두 꺼내기
    List<Task> findAll();

    // 번호로 하나 찾기 (없으면 null)
    Task findById(int id);

    // 새로 넣기
    Task save(String title, String owner,
              String due, String priority);

    // 지우기
    void deleteById(int id);
}
