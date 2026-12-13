
package ie.dbs.skillpath.entity;

import jakarta.persistence.*;

// Maps this Java class to a database entity.
@Entity
@Table(name = "skills")
public class Skill {

    // Primary key, generated automatically by PostgreSQL.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Skill name is required and must be unique.
    @Column(name = "skill_name", nullable = false,
            unique = true, length = 100)
    private String skillName;

    // Stores the category of the skill.
    @Column(length = 100)
    private String category;

    // Stores a description of the skill.
    @Column(length = 500)
    private String description;

    // No-argument constructor required by JPA.
    protected Skill() {
    }

    // Constructor used to create a Skill object with its details.
    public Skill(String skillName, String category, String description) {
        this.skillName = skillName;
        this.category = category;
        this.description = description;
    }

    // Returns the generated ID.
    public Long getId() {
        return id;
    }

    // Returns the skill name.
    public String getSkillName() {
        return skillName;
    }

    // Updates the skill name.
    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    // Returns the category.
    public String getCategory() {
        return category;
    }

    // Updates the category.
    public void setCategory(String category) {
        this.category = category;
    }

    // Returns the description.
    public String getDescription() {
        return description;
    }

    // Updates the description.
    public void setDescription(String description) {
        this.description = description;
    }
}
