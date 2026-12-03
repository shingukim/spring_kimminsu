package com.example.demo.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.entity.Task;

// 데이터베이스 대신 "메모리"에 보관하는 창고
@Repository
public class MemoryTaskRepository implements TaskRepository {

    private final List<Task> store = new ArrayList<>();
    private int nextId = 1;

    // 서버가 켜질 때 연습용 업무 4건을 넣어 둡니다
    public MemoryTaskRepository() {
        save("요구사항 정리", "김철수", day(-2), "높음").setStatus("완료");
        save("화면 설계서 작성", "이영희", day(-1), "보통");
        save("DB 테이블 설계", "박민수", day(3), "높음");
        save("테스트 계획 수립", "최지영", day(7), "낮음");
    }

    // 오늘부터 n일 뒤 날짜
    private String day(int n) {
        return LocalDate.now().plusDays(n).toString();
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(store);
    }

    @Override
    public Task findById(int id) {
        for (Task task : store) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    @Override
    public Task save(String title, String owner, String due, String priority) {
        Task task = new Task(nextId, title, owner, due, priority, "진행");
        nextId++;
        store.add(task);
        return task;
    }

    @Override
    public void deleteById(int id) {
        store.removeIf(task -> task.getId() == id);
    }
}
