package com.example.interview.work_project_spring.controller;

import com.example.interview.work_project_spring.model.TPost;
import com.example.interview.work_project_spring.service.TPostService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class TPostController {

    private final TPostService tPostService;

    @GetMapping("/posts")
    public ResponseEntity<List<TPost>> getPosts() {
        List<TPost> allPosts = tPostService.getAllPosts();
        return ResponseEntity.ok(allPosts);
    }
}
