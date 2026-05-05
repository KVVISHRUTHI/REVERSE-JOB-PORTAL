package com.example.backend.service;

import com.example.backend.entity.*;
import com.example.backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    private final OfferRepository offerRepo;
    private final StudentRepository studentRepo;
    private final CompanyRepository companyRepo;

    public OfferService(OfferRepository offerRepo,
                        StudentRepository studentRepo,
                        CompanyRepository companyRepo) {
        this.offerRepo = offerRepo;
        this.studentRepo = studentRepo;
        this.companyRepo = companyRepo;
    }

    public List<Offer> getAll() {
        return offerRepo.findAll();
    }

    public Offer create(int stdId, int cmpId, String role) {
        Student student = studentRepo.findById(stdId).orElseThrow();
        Company company = companyRepo.findById(cmpId).orElseThrow();

        Offer offer = new Offer();
        offer.setStudent(student);
        offer.setCompany(company);
        offer.setRole(role);

        return offerRepo.save(offer);
    }

    public void delete(int id) {
        offerRepo.deleteById(id);
    }
}