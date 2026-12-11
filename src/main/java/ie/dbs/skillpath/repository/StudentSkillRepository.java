
package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.StudentSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

public interface StudentSkillRepository
        extends JpaRepository<StudentSkill, Long> {

    @Query("SELECT ss FROM StudentSkill ss JOIN FETCH ss.skill WHERE ss.student.id = :studentId")
    List<StudentSkill> findByStudentId(@Param("studentId") Long studentId);

    boolean existsByStudentIdAndSkillId(Long studentId, Long skillId);

    @Query("SELECT ss.skill.id FROM StudentSkill ss WHERE ss.student.id = :studentId")
    Set<Long> findSkillIdsByStudentId(@Param("studentId") Long studentId);
}
