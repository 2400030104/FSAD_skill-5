package klu.SpringBoot_skill5;



import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Spring Boot";
    private String dateOfCompletion = "2026-01-15";

    public Certification() {
        System.out.println("Certification Bean Created");
    }

    @Override
    public String toString() {
        return "Certification [id=" + id +
                ", name=" + name +
                ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}

