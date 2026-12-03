package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Result;
import com.example.demo.entity.Summary;
import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

// 진짜 일을 하는 주방 (검사 · 계산)
@Service
@RequiredArgsConstructor
public class TaskService {

    // 생성자 주입 : 스프링이 창고(Repository)를 넣어 줍니다
    private final TaskRepository repository;

    // ① 목록 보기
    public Result list() {
        return reply(true, "목록을 불러왔습니다.");
    }

    // ② 새 업무 등록 : 입력값을 검사하고 저장
    public Result add(String title, String owner, String due, String priority) {
        if (title.isBlank() || owner.isBlank() || due.isBlank()) {
            return reply(false, "업무명, 담당자, 마감일을 모두 입력해 주세요.");
        }
        Task task = repository.save(title.trim(), owner.trim(), due, priority);
        return reply(true, task.getOwner() + " 님의 업무가 "
                + task.getId() + "번으로 등록되었습니다.");
    }

    // ③ 완료 ↔ 진행 바꾸기
    public Result toggle(int id) {
        Task task = repository.findById(id);
        if (task == null) {
            return reply(false, id + "번 업무가 없습니다.");
        }
        if (task.getStatus().equals("완료")) {
            task.setStatus("진행");
        } else {
            task.setStatus("완료");
        }
        return reply(true, id + "번 업무를 '" + task.getStatus() + "' 상태로 바꿨습니다.");
    }

    // ④ 삭제
    public Result delete(int id) {
        if (repository.findById(id) == null) {
            return reply(false, id + "번 업무가 없습니다.");
        }
        repository.deleteById(id);
        return reply(true, id + "번 업무를 삭제했습니다.");
    }

    // ⑤ 담당자 현황 : 이름을 받아 계산한 결과를 돌려주기
    public Result report(String owner) {
        List<Task> mine = new ArrayList<>();
        for (Task task : repository.findAll()) {
            if (task.getOwner().equals(owner.trim())) {
                mine.add(task);
            }
        }
        if (mine.isEmpty()) {
            return new Result(false, "'" + owner + "' 님의 업무가 없습니다.",
                    mine, summarize(mine));
        }
        Summary s = summarize(mine);
        String message = owner.trim() + " 님 : 전체 " + s.getTotal() + "건, 완료 "
                + s.getDone() + "건, 기한 지남 " + s.getLate() + "건, 완료율 "
                + s.getRate() + "%";
        return new Result(true, message, mine, s);
    }

    // 답장 만들기 (여러 메서드가 함께 씀)
    private Result reply(boolean success, String message) {
        List<Task> tasks = repository.findAll();
        return new Result(success, message, tasks, summarize(tasks));
    }

    // 숫자 계산
    private Summary summarize(List<Task> tasks) {
        String today = LocalDate.now().toString();
        int done = 0;
        int late = 0;
        for (Task task : tasks) {
            if (task.getStatus().equals("완료")) {
                done++;
            } else if (task.getDue().compareTo(today) < 0) {
                late++;
            }
        }
        int total = tasks.size();
        int rate = 0;
        if (total > 0) {
            rate = Math.round(done * 100f / total);
        }
        return new Summary(total, total - done, done, late, rate);
    }
}
