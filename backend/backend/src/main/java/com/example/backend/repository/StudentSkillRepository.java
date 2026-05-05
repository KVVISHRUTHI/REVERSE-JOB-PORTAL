package com.example.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.entity.StudentSkill;

@Repository
public interface StudentSkillRepository extends JpaRepository<StudentSkill, Integer> {

    // Optional but useful
    List<StudentSkill> findByStudent_StdId(int stdId);

    List<StudentSkill> findBySkill_SkillId(int skillId);
}