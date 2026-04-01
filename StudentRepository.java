// Experiment 08 - Student Entity with city field
import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String city;
    private double marks;

    public Student() {}

    public int getId()       { return id; }
    public String getName()  { return name; }
    public String getEmail() { return email; }
    public String getCity()  { return city; }
    public double getMarks() { return marks; }

    public void setId(int id)          { this.id = id; }
    public void setName(String name)   { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCity(String city)   { this.city = city; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', city='" + city + "', marks=" + marks + "}";
    }
}
