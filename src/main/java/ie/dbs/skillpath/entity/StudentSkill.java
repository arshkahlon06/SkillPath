
package ie.dbs.skillpath.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

// Maps this class to the student_skills database table.
@Entity
@Table(
        name = "student_skills",

        // Prevents the same student from adding the same skill twice.
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"user_id", "skill_id"}
                )
        }
)
public class StudentSkill {

    // Primary key generated automatically by the database.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many student-skill records can belong to one user.
    // LAZY delays loading the related User until accessed.
    // user_id is the foreign key referencing users.id.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User student;

    // Many student-skill records can reference one skill.
    // skill_id is the foreign key referencing skills.id.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    // Requires a proficiency value when validation is triggered.
    // Stores the enum value as text in the database.
    @NotNull(message = "Please select a proficiency level.")
    @Enumerated(EnumType.STRING)
    @Column(name = "proficiency_level", nullable = false)
    private ProficiencyLevel proficiencyLevel;

    // Stores when this student-skill record was last updated.
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // No-argument constructor required by JPA.
    protected StudentSkill() {
    }

    // Creates a student-skill record with its related entities.
    public StudentSkill(User student, Skill skill,
                        ProficiencyLevel proficiencyLevel) {
        this.student = student;
        this.skill = skill;
        this.proficiencyLevel = proficiencyLevel;
    }

    // Automatically updates the timestamp before insert or update.
    @PrePersist
    @PreUpdate
    protected void updateTimestamp() {
        updatedAt = LocalDateTime.now();
    }

    // Returns the record ID.
    public Long getId() {
        return id;
    }

    // Returns the associated student.
    public User getStudent() {
        return student;
    }

    // Changes the associated student.
    public void setStudent(User student) {
        this.student = student;
    }

    // Returns the associated skill.
    public Skill getSkill() {
        return skill;
    }

    // Changes the associated skill.
    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    // Returns the student's proficiency level.
    public ProficiencyLevel getProficiencyLevel() {
        return proficiencyLevel;
    }

    // Updates the proficiency level.
    public void setProficiencyLevel(ProficiencyLevel proficiencyLevel) {
        this.proficiencyLevel = proficiencyLevel;
    }

    // Returns the last updated date and time.
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
