
package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.StudentSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

// Repository responsible for database operations involving StudentSkill.
// JpaRepository provides built-in CRUD methods.
// StudentSkill is the entity, and Long is the type of its primary key.
public interface StudentSkillRepository
        extends JpaRepository<StudentSkill, Long> {

    // Custom JPQL query to retrieve all skills belonging to a student.
    // JOIN FETCH loads the related Skill entity together with StudentSkill,
    // avoiding a separate lazy-loading query when the skill is accessed.
    // The query filters records using the student's ID.
    @Query("SELECT ss FROM StudentSkill ss JOIN FETCH ss.skill WHERE ss.student.id = :studentId")
    List<StudentSkill> findByStudentId(@Param("studentId") Long studentId);

    // Spring Data JPA generates this query from the method name.
    // Checks whether a particular student has already selected a skill.
    // Returns true if the relationship exists, otherwise false.
    boolean existsByStudentIdAndSkillId(Long studentId, Long skillId);

    // Custom JPQL query that retrieves only the skill IDs
    // associated with the specified student.
    // Returns the IDs as a Set, avoiding duplicate values.
    @Query("SELECT ss.skill.id FROM StudentSkill ss WHERE ss.student.id = :studentId")
    Set<Long> findSkillIdsByStudentId(@Param("studentId") Long studentId);
}
