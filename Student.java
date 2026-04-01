// Experiment 08 - Spring Boot JPQL - Main Demo
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.*;

import java.util.List;

@SpringBootApplication
public class JpqlDemoApp implements CommandLineRunner {

    @Autowired
    private StudentRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(JpqlDemoApp.class, args);
    }

    @Override
    public void run(String... args) {

        // Derived: findByName
        System.out.println("--- findByName(\"Pradeep\") ---");
        repo.findByName("Pradeep").forEach(System.out::println);

        // Derived: findByMarksGreaterThan
        System.out.println("--- findByMarksGreaterThan(80.0) ---");
        repo.findByMarksGreaterThan(80.0).forEach(System.out::println);

        // Custom @Query
        System.out.println("--- @Query: findTopStudentsByCity(75.0, \"Hyderabad\") ---");
        repo.findTopStudentsByCity(75.0, "Hyderabad").forEach(System.out::println);

        // Modifying update
        System.out.println("--- updateMarks(id=2, marks=90.0) ---");
        int rows = repo.updateMarks(2, 90.0);
        System.out.println("Rows updated: " + rows);

        // Pagination
        System.out.println("--- Pagination (page=0, size=3, sort=marks DESC) ---");
        Pageable pg = PageRequest.of(0, 3, Sort.by("marks").descending());
        Page<Student> page = repo.findAll(pg);
        System.out.println("Total students : " + page.getTotalElements());
        System.out.println("Total pages    : " + page.getTotalPages());
        System.out.println("Page 1 content :");
        page.getContent().forEach(s ->
            System.out.println("  " + s.getName() + " - " + s.getMarks()));
    }
}
