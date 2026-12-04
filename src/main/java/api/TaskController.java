package api;

import domain.TaskManager;
import domain.Task;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@RestController
public class TaskController {
    private final TaskManager manager;

    public TaskController(TaskManager manager) {
        this.manager = manager;
    }

    @GetMapping("/tasks")
    public ArrayList<Task> getTasks() {
        return manager.getTasks();

    }

    @PostMapping("/tasks")
    public void addTask(@RequestBody String title) {
        manager.addTask(title);
    }

}
