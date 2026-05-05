package com.example.backend.service;

import com.example.backend.entity.Student;
import com.example.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(int id) {
        return repo.findById(id).orElseThrow();
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public Student update(int id, Student s) {
        Student existing = getById(id);
        existing.setStdName(s.getStdName());
        existing.setStdEmail(s.getStdEmail());
        return repo.save(existing);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}