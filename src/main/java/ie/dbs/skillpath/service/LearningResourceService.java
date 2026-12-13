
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

// Marks this class as a Spring-managed service component.
// It contains the business logic for learning resources.
@Service
public class LearningResourceService {

    // Creates a logger for recording important application events.
    private static final Logger logger =
            LoggerFactory.getLogger(LearningResourceService.class);

    // Repositories used to access learning resources and skills.
    private final LearningResourceRepository resourceRepository;
    private final SkillRepository skillRepository;

    // Constructor injection: Spring provides both repository dependencies.
    public LearningResourceService(
            LearningResourceRepository resourceRepository,
            SkillRepository skillRepository) {
        this.resourceRepository = resourceRepository;
        this.skillRepository = skillRepository;
    }

    // ADD: Save a new learning resource.
    @Transactional
    public LearningResource addResource(LearningResource resource) {

        // Save the resource through the repository.
        LearningResource savedResource = resourceRepository.save(resource);

        // Record a successful creation in the application logs.
        logger.info("Learning resource created: ID={}, Title={}",
                savedResource.getId(), savedResource.getTitle());

        return savedResource;
    }

    // READ: Retrieve all learning resources.
    @Transactional(readOnly = true)
    public List<LearningResource> getAllResources() {
        return resourceRepository.findAll();
    }

    // READ: Find a resource using its ID.
    @Transactional(readOnly = true)
    public LearningResource getResourceById(Long id) {

        // If the resource does not exist, throw a custom exception.
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Learning resource with ID " + id + " was not found."
                ));
    }

    // UPDATE: Modify an existing learning resource.
    @Transactional
    public LearningResource updateResource(
            Long id, LearningResource updatedResource) {

        // First, retrieve the existing resource.
        LearningResource existing = getResourceById(id);

        // Update its fields with the submitted values.
        existing.setTitle(updatedResource.getTitle());
        existing.setDescription(updatedResource.getDescription());
        existing.setResourceUrl(updatedResource.getResourceUrl());
        existing.setResourceType(updatedResource.getResourceType());

        // Save the updated resource.
        return resourceRepository.save(existing);
    }

    // DELETE: Remove a learning resource.
    @Transactional
    public void deleteResource(Long id) {

        // Check that the resource exists before deleting it.
        LearningResource existing = getResourceById(id);

        resourceRepository.delete(existing);

        // Record the successful deletion in the application logs.
        logger.info("Learning resource deleted: ID={}, Title={}",
                existing.getId(), existing.getTitle());
    }

    // LINK: Associate an existing resource with an existing skill.
    @Transactional
    public LearningResource linkResourceToSkill(
            Long resourceId, Long skillId) {

        // Find the learning resource or throw an exception.
        LearningResource resource = getResourceById(resourceId);

        // Find the skill or throw an exception if it does not exist.
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Skill not found."));

        // Add the skill to the resource's associated skills collection.
        resource.getSkills().add(skill);

        // Save the updated relationship.
        return resourceRepository.save(resource);
    }

    // RECOMMEND: Retrieve resources related to a student's selected skills.
    @Transactional(readOnly = true)
    public List<LearningResource> getRecommendedResources(Long studentId) {

        // Call the custom JPQL query defined in the repository.
        return resourceRepository.findRecommendedForStudent(studentId);
    }
}
