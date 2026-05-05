package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.entity.Skill;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Integer> {
}