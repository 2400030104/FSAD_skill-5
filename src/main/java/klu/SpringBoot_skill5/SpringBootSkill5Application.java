package klu.SpringBoot_skill5;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class SpringBootSkill5Application {

    @Autowired
    private Student student;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSkill5Application.class, args);
    }

    @jakarta.annotation.PostConstruct
    public void run() {
        student.displayDetails();
    }
}







