
package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.LearningResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LearningResourceRepository
        extends JpaRepository<LearningResource, Long> {

    @Query("""
        SELECT DISTINCT lr
        FROM LearningResource lr
        JOIN lr.skills skill
        WHERE skill.id IN (
            SELECT ss.skill.id
            FROM StudentSkill ss
            WHERE ss.student.id = :studentId
        )
        """)
    List<LearningResource> findRecommendedForStudent(
            @Param("studentId") Long studentId);
}
