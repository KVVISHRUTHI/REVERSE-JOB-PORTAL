package com.example.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.entity.Skill;
import com.example.backend.repository.SkillRepository;

@RestController
@RequestMapping("/skills")
@CrossOrigin("*")
public class SkillController {

    private final SkillRepository repo;

    public SkillController(SkillRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Object getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Skill create(@RequestBody Skill s) {
        return repo.save(s);
    }
}