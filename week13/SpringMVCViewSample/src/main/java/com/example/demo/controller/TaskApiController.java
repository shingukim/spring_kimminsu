package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Result;
import com.example.demo.service.TaskService;

import lombok.RequiredArgsConstructor;

// 주문을 받고, 화면 대신 "데이터"를 돌려주는 직원
@RestController
@RequestMapping("api/tasks")
@RequiredArgsConstructor
public class TaskApiController {

    private final TaskService service;

    // GET  /api/tasks/list
    @GetMapping("list")
    public Result list() {
        return service.list();
    }

    // GET  /api/tasks/report?owner=김철수
    @GetMapping("report")
    public Result report(@RequestParam("owner") String owner) {
        return service.report(owner);
    }

    // POST /api/tasks/add
    @PostMapping("add")
    public Result add(@RequestParam("title") String title,
                      @RequestParam("owner") String owner,
                      @RequestParam("due") String due,
                      @RequestParam("priority") String priority) {
        return service.add(title, owner, due, priority);
    }

    // POST /api/tasks/toggle
    @PostMapping("toggle")
    public Result toggle(@RequestParam("id") int id) {
        return service.toggle(id);
    }

    // POST /api/tasks/delete
    @PostMapping("delete")
    public Result delete(@RequestParam("id") int id) {
        return service.delete(id);
    }
}
