package api;

import domain.TaskManager;
import domain.Task;
import domain.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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
    @PatchMapping("/tasks/{number}")

    public Task markDone(@PathVariable int number){
        return manager.markDone(number);
    }
    @DeleteMapping("/tasks/{number}")
    public Task deleteTask(@PathVariable int number)
    {
        return manager.deleteTask(number);
    }
    @ExceptionHandler(TaskNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(TaskNotFoundException e){
        return e.getMessage();
    }



}
