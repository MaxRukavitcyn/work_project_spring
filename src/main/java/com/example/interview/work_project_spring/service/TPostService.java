package com.example.interview.work_project_spring.service;

import com.example.interview.work_project_spring.model.TPost;
import com.example.interview.work_project_spring.repository.TPostRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@AllArgsConstructor
public class TPostService {

    private final TPostRepository tPostRepository;

    public List<TPost> getAllPosts() {
       return tPostRepository.findAll();
    }

    public TPost fetchPostById(int id) {
        RestClient restClient = RestClient.create();
        String url = String.format("https://jsonplaceholder.typicode.com/posts/%d", id);
        return restClient
                .get()
                .uri(url)
                .retrieve()
                .body(TPost.class);

    }

    public void save(TPost tPost) {
        tPostRepository.save(tPost);
    }
}
