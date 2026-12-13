package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.LearningResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// Repository interface for database operations involving LearningResource.
// JpaRepository provides built-in CRUD operations.
public interface LearningResourceRepository
        extends JpaRepository<LearningResource, Long> {

    // Custom JPQL query to find resources related to a student's skills.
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

    // Returns a list of recommended resources for the given student ID.
    // @Param connects the Java parameter to :studentId in the query.
    List<LearningResource> findRecommendedForStudent(
            @Param("studentId") Long studentId);
}