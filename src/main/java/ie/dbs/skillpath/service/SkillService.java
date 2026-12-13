
package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.repository.SkillRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Marks this class as a Spring-managed service.
// It contains the business logic for managing skills.
@Service
public class SkillService {

    // Repository used to communicate with the database.
    private final SkillRepository skillRepository;

    // Constructor injection: Spring provides the repository dependency.
    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    // CREATE: Add a new skill to the catalogue.
    @Transactional
    public Skill addSkill(Skill skill) {

        // Check whether a skill with this name already exists.
        if (skillRepository.existsBySkillName(skill.getSkillName())) {

            // Prevent adding a duplicate skill.
            throw new IllegalArgumentException(
                    "This skill already exists."
            );
        }

        // Save the new skill to the database.
        return skillRepository.save(skill);
    }

    // READ: Retrieve all available skills.
    @Transactional(readOnly = true)
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    // READ: Find one skill using its ID.
    @Transactional(readOnly = true)
    public Skill getSkillById(Long id) {

        // Find the skill or throw an exception if it doesn't exist.
        return skillRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Skill not found."
                ));
    }

    // UPDATE: Modify an existing skill.
    @Transactional
    public Skill updateSkill(Long id, Skill updatedSkill) {

        // First retrieve the existing skill.
        Skill existingSkill = getSkillById(id);

        // Update the existing skill's fields.
        existingSkill.setSkillName(updatedSkill.getSkillName());
        existingSkill.setCategory(updatedSkill.getCategory());
        existingSkill.setDescription(updatedSkill.getDescription());

        // Save the updated skill.
        return skillRepository.save(existingSkill);
    }

    // DELETE: Remove a skill from the catalogue.
    @Transactional
    public void deleteSkill(Long id) {

        // Find the skill before attempting deletion.
        Skill skill = getSkillById(id);

        // Delete the skill from the database.
        skillRepository.delete(skill);
    }
}
