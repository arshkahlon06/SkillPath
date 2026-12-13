
package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repository interface for database operations involving Skill.
// Spring Data JPA automatically provides its implementation.
public interface SkillRepository extends JpaRepository<Skill, Long> {

    // Finds a skill using its name.
    // Returns an Optional because the skill might not exist.
    Optional<Skill> findBySkillName(String skillName);

    // Checks whether a skill with the given name already exists.
    // Returns true if it exists, otherwise false.
    boolean existsBySkillName(String skillName);
}
