
package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.LearningResource;
import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.repository.LearningResourceRepository;
import ie.dbs.skillpath.repository.SkillRepository;
import ie.dbs.skillpath.exception.ResourceNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LearningResourceService {

    private static final Logger logger =
            LoggerFactory.getLogger(LearningResourceService.class);

    private final LearningResourceRepository resourceRepository;
    private final SkillRepository skillRepository;

    public LearningResourceService(
            LearningResourceRepository resourceRepository,
            SkillRepository skillRepository) {
        this.resourceRepository = resourceRepository;
        this.skillRepository = skillRepository;
    }

    // Add a new learning resource.
    @Transactional
    public LearningResource addResource(LearningResource resource) {
        LearningResource savedResource = resourceRepository.save(resource);

        logger.info("Learning resource created: ID={}, Title={}",
                savedResource.getId(), savedResource.getTitle());

        return savedResource;
    }

    // Retrieve all learning resources.
    @Transactional(readOnly = true)
    public List<LearningResource> getAllResources() {
        return resourceRepository.findAll();
    }

    // Find one resource by its ID.
    @Transactional(readOnly = true)
    public LearningResource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Learning resource with ID " + id + " was not found."
                ));
    }

    // Update an existing resource.
    @Transactional
    public LearningResource updateResource(
            Long id, LearningResource updatedResource) {

        LearningResource existing = getResourceById(id);

        existing.setTitle(updatedResource.getTitle());
        existing.setDescription(updatedResource.getDescription());
        existing.setResourceUrl(updatedResource.getResourceUrl());
        existing.setResourceType(updatedResource.getResourceType());

        return resourceRepository.save(existing);
    }

    // Delete a resource.
    @Transactional
    public void deleteResource(Long id) {
        LearningResource existing = getResourceById(id);
        resourceRepository.delete(existing);

        logger.info("Learning resource deleted: ID={}, Title={}",
                existing.getId(), existing.getTitle());
    }

    // Link a learning resource to a skill.
    @Transactional
    public LearningResource linkResourceToSkill(
            Long resourceId, Long skillId) {

        LearningResource resource = getResourceById(resourceId);

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Skill not found."));

        resource.getSkills().add(skill);

        return resourceRepository.save(resource);
    }

    // Retrieve resources related to a student's skills.
    @Transactional(readOnly = true)
    public List<LearningResource> getRecommendedResources(Long studentId) {
        return resourceRepository.findRecommendedForStudent(studentId);
    }
}
