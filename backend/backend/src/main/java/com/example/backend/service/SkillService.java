package com.example.backend.service;

import com.example.backend.entity.Skill;
import com.example.backend.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository repo;

    public SkillService(SkillRepository repo) {
        this.repo = repo;
    }

    public List<Skill> getAll() {
        return repo.findAll();
    }

    public Skill save(Skill s) {
        return repo.save(s);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}