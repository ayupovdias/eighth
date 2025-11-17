package tyre.example.dem.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tyre.example.dem.entities.Project;
@Repository
@Transactional
public interface ProjectRepository extends JpaRepository<Project, Long> {

}
