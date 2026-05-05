package com.example.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.entity.StudentSkill;
import com.example.backend.repository.StudentSkillRepository;

@RestController
@RequestMapping("/student-skills")
@CrossOrigin("*")
public class StudentSkillController {

    private final StudentSkillRepository repo;

    public StudentSkillController(StudentSkillRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Object getAll() {
        return repo.findAll();
    }

    @PostMapping
    public StudentSkill create(@RequestBody StudentSkill ss) {
        return repo.save(ss);
    }
}