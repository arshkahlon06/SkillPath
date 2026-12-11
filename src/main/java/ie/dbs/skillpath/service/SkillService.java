package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.repository.SkillRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    // Add a new skill to the catalogue.
    @Transactional
    public Skill addSkill(Skill skill) {

        if (skillRepository.existsBySkillName(skill.getSkillName())) {
            throw new IllegalArgumentException(
                    "This skill already exists."
            );
        }

        return skillRepository.save(skill);
    }

    // Retrieve all available skills.
    @Transactional(readOnly = true)
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    // Find one skill using its ID.
    @Transactional(readOnly = true)
    public Skill getSkillById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Skill not found."
                ));
    }

    // Update an existing skill.
    @Transactional
    public Skill updateSkill(Long id, Skill updatedSkill) {

        Skill existingSkill = getSkillById(id);

        existingSkill.setSkillName(updatedSkill.getSkillName());
        existingSkill.setCategory(updatedSkill.getCategory());
        existingSkill.setDescription(updatedSkill.getDescription());

        return skillRepository.save(existingSkill);
    }

    // Delete a skill from the catalogue.
    @Transactional
    public void deleteSkill(Long id) {
        Skill skill = getSkillById(id);
        skillRepository.delete(skill);
    }
}