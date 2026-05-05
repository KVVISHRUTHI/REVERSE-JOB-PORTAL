package com.example.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.entity.Offer;
import com.example.backend.repository.OfferRepository;

@RestController
@RequestMapping("/offers")
@CrossOrigin("*")
public class OfferController {

    private final OfferRepository repo;

    public OfferController(OfferRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Object getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Offer create(@RequestBody Offer offer) {
        return repo.save(offer);
    }
}