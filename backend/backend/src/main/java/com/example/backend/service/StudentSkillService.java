package com.example.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.entity.Skill;
import com.example.backend.entity.Student;
import com.example.backend.entity.StudentSkill;
import com.example.backend.repository.SkillRepository;
import com.example.backend.repository.StudentRepository;
import com.example.backend.repository.StudentSkillRepository;

@Service
public class StudentSkillService {

    @Autowired
    private StudentSkillRepository ssRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private SkillRepository skillRepo;

    public List<StudentSkill> getAll() {
        return ssRepo.findAll();
    }

    public StudentSkill create(int stdId, int skillId, String level) {

        Student student = studentRepo.findById(stdId).get();
        Skill skill = skillRepo.findById(skillId).get();

        StudentSkill ss = new StudentSkill(student, skill, level);
        return ssRepo.save(ss);
    }

    public void delete(int id) {
        ssRepo.deleteById(id);
    }
}