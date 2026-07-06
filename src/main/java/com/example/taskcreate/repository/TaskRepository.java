package com.example.taskcreate.repository;

import com.example.taskcreate.model.Task;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(100);
    public TaskRepository() {
        // prepopulate empty
    }
    public List<Task> findAll() { return tasks; }
    public Task save(Task t) {
        if (t.getId() == null) {
            t.setId(seq.incrementAndGet());
        }
        tasks.add(t);
        return t;
    }
}
