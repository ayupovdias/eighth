package tyre.example.dem.entities;
import lombok.Data;
import jakarta.persistence.*;
@Data
@Entity
public class Project{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(length=50)
    private String name;
    @Column(length=200)
    private String description;
}