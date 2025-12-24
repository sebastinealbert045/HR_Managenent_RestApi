package SpringBoot.HR_Management_RestApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"SpringBoot.HR_managent_RestApi", "controller","model"})


public class App {
    public static void main(String[] args) {
    	 SpringApplication.run(App.class, args); 
    }
}
