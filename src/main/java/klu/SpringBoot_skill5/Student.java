package klu.SpringBoot_skill5;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "Rahul";
    private String gender = "Male";

    @Autowired
    private Certification certification;

    public Student() {
        System.out.println("Student Bean Created");
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Certification Details: " + certification);
    }
}

