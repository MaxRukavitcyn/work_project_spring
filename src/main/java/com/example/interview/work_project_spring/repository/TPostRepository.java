package com.example.interview.work_project_spring.repository;

import com.example.interview.work_project_spring.model.TPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TPostRepository extends JpaRepository<TPost, Integer> {
}
