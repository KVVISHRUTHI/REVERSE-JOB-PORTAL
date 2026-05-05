package com.example.backend.service;

import com.example.backend.entity.Company;
import com.example.backend.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository repo;

    public CompanyService(CompanyRepository repo) {
        this.repo = repo;
    }

    public List<Company> getAll() {
        return repo.findAll();
    }

    public Company save(Company c) {
        return repo.save(c);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}