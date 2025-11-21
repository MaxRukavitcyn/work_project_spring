package com.example.interview.work_project_spring.misc;

import com.example.interview.work_project_spring.model.TPost;
import com.example.interview.work_project_spring.service.TPostService;
import lombok.AllArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@EnableScheduling
@AllArgsConstructor
public class Schedule {

    private TPostService postService;

    @EventListener(ApplicationReadyEvent.class)
    public void schedule() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        AtomicInteger id = new AtomicInteger(2);
        Runnable task = () -> {
            System.out.println("Выполняется задача по занесению постов в " + java.time.LocalTime.now());
            id.getAndIncrement();
            TPost tPost = postService.fetchPostById(id.get());
            tPost.setId(null);
            postService.save(tPost);
        };

        // Запуск задачи с задержкой 2 секунды, затем каждые 5 секунд
        scheduler.scheduleAtFixedRate(task, 2, 5, TimeUnit.SECONDS);

        // Остановка через 100 секунд (для примера)
        scheduler.schedule(() -> {
            scheduler.shutdown();
            System.out.println("Планировщик остановлен.");
        }, 100, TimeUnit.SECONDS);
    }
}
