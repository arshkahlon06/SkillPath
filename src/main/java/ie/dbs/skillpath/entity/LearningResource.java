package ie.dbs.skillpath.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

// Marks this class as a JPA entity, mapped to the database table.
@Entity
@Table(name = "learning_resources")
public class LearningResource {

    // Primary key, generated automatically by the database.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Resource title is required and can contain up to 150 characters.
    @Column(nullable = false, length = 150)
    private String title;

    // Optional description of the learning resource.
    @Column(length = 1000)
    private String description;

    // URL that directs the student to the learning material.
    @Column(name = "resource_url", nullable = false, length = 500)
    private String resourceUrl;

    // Describes the type of resource, such as Course or Video.
    @Column(name = "resource_type", length = 50)
    private String resourceType;

    // A resource can be linked to multiple skills.
    // HashSet stores the linked skills and prevents duplicate entries
    // within this Java collection.
    @ManyToMany
    @JoinTable(
            name = "skill_resources",

            // Foreign key referring to this entity's ID.
            joinColumns = @JoinColumn(name = "resource_id"),

            // Foreign key referring to the Skill entity's ID.
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills = new HashSet<>();

    // Required by JPA when it creates entity objects from database records.
    protected LearningResource() {
    }

    // Constructor used when creating a new learning resource.
    public LearningResource(String title, String description,
                            String resourceUrl, String resourceType) {
        this.title = title;
        this.description = description;
        this.resourceUrl = resourceUrl;
        this.resourceType = resourceType;
    }

    // Getters retrieve field values; setters update them.
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResourceUrl() {
        return resourceUrl;
    }

    public void setResourceUrl(String resourceUrl) {
        this.resourceUrl = resourceUrl;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    // Returns the skills associated with this resource.
    public Set<Skill> getSkills() {
        return skills;
    }

    // Updates the skills associated with this resource.
    public void setSkills(Set<Skill> skills) {
        this.skills = skills;
    }
}