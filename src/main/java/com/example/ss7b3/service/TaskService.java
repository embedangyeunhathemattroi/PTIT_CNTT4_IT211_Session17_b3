package com.example.ss7b3.service;

import com.example.ss7b3.model.Task;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service("taskService")
public class TaskService {

    private final Map<UUID, Task> tasks = new HashMap<>();

    public TaskService() {

        UUID task1 =
                UUID.fromString("11111111-1111-1111-1111-111111111111");

        UUID task2 =
                UUID.fromString("22222222-2222-2222-2222-222222222222");

        tasks.put(
                task1,
                new Task(task1, "dev", "dev")
        );

        tasks.put(
                task2,
                new Task(task2, "qa", "qa")
        );
    }

    // kiểm tra task có thuộc user hay không
    public boolean isTaskOwner(UUID taskId, String username) {

        Task task = tasks.get(taskId);

        return task != null &&
                task.getOwner().equals(username);
    }

    // lấy người tạo task
    public String getTaskCreator(UUID taskId) {

        Task task = tasks.get(taskId);

        return task == null
                ? null
                : task.getCreator();
    }

    // kiểm tra người tạo task
    public boolean isTaskCreator(UUID taskId, String username) {

        Task task = tasks.get(taskId);

        return task != null &&
                task.getCreator().equals(username);
    }
}