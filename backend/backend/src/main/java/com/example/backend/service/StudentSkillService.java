package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.entity.Skill;
import com.example.backend.entity.Student;
import com.example.backend.entity.StudentSkill;
import com.example.backend.repository.SkillRepository;
import com.example.backend.repository.StudentRepository;
import com.example.backend.repository.StudentSkillRepository;

@Service
public class StudentSkillService {

    private final StudentSkillRepository ssRepo;
    private final StudentRepository studentRepo;
    private final SkillRepository skillRepo;

    public StudentSkillService(StudentSkillRepository ssRepo,
                               StudentRepository studentRepo,
                               SkillRepository skillRepo) {
        this.ssRepo = ssRepo;
        this.studentRepo = studentRepo;
        this.skillRepo = skillRepo;
    }

    
    public List<StudentSkill> getAll() {
        return ssRepo.findAll();
    }

    
    public StudentSkill create(int stdId, int skillId, String level) {

        
        Student student = studentRepo.findById(stdId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Skill skill = skillRepo.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        
        StudentSkill ss = new StudentSkill();
        ss.setStudent(student);
        ss.setSkill(skill);
        ss.setProficiencyLevel(level);

        
        StudentSkill saved = ssRepo.save(ss);

        
        return ssRepo.findById(saved.getId())
                .orElseThrow(() -> new RuntimeException("Saved record not found"));
    }

    // DELETE
    public void delete(int id) {
        if (!ssRepo.existsById(id)) {
            throw new RuntimeException("StudentSkill not found");
        }
        ssRepo.deleteById(id);
    }
}