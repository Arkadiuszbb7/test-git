package app;
import domain.TaskManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@SpringBootApplication(scanBasePackages = "api")

public class TodoWebApplication {
    public static void main(String[] args){
        SpringApplication.run(TodoWebApplication.class, args);
    }
    @Bean
    public TaskManager taskManager(){
        return new TaskManager();
    }

}
