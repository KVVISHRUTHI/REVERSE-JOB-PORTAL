package com.example.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.entity.StudentSkill;
import com.example.backend.service.StudentSkillService;

@RestController
@RequestMapping("/student-skills")
@CrossOrigin("*")
public class StudentSkillController {

    private final StudentSkillService service;

    public StudentSkillController(StudentSkillService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudentSkill> getAll() {
        return service.getAll();
    }

    @PostMapping
    public StudentSkill create(@RequestParam int stdId,
                               @RequestParam int skillId,
                               @RequestParam String level) {
        return service.create(stdId, skillId, level);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}