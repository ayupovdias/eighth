package tyre.example.dem.entities;
import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(length=50)
    private String title;
    @Column(length=200)
    private String details;
    private int status;
    @ManyToOne(fetch=FetchType.LAZY)
    private Project project;
}
