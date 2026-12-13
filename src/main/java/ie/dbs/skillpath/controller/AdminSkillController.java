
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.service.SkillService;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Handles administrator requests for adding and deleting skills.
@Controller
public class AdminSkillController {

    // Service responsible for the business logic related to skills.
    private final SkillService skillService;

    // Constructor injection: Spring provides the SkillService dependency.
    public AdminSkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    // Handles POST requests when an administrator adds a new skill.
    @PostMapping("/admin/skills/add")
    public String addSkill(
            // Receives form values. Required is false so we can validate
            // missing values ourselves and display custom error messages.
            @RequestParam(required = false) String skillName,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        try {
            // Check that the skill name has been provided.
            if (skillName == null || skillName.isBlank()) {
                throw new IllegalArgumentException(
                        "Skill name is required.");
            }

            // Check that the skill name does not exceed 100 characters.
            if (skillName.trim().length() > 100) {
                throw new IllegalArgumentException(
                        "Skill name cannot exceed 100 characters.");
            }

            // Check that a category has been provided.
            if (category == null || category.isBlank()) {
                throw new IllegalArgumentException(
                        "Skill category is required.");
            }

            // Check that the category does not exceed 100 characters.
            if (category.trim().length() > 100) {
                throw new IllegalArgumentException(
                        "Category cannot exceed 100 characters.");
            }

            // Check the optional description length if one was provided.
            if (description != null && description.trim().length() > 500) {
                throw new IllegalArgumentException(
                        "Description cannot exceed 500 characters.");
            }

            // Create a Skill object using the submitted form values.
            // trim() removes unnecessary spaces at the beginning and end.
            // If description is null, an empty string is used instead.
            Skill skill = new Skill(
                    skillName.trim(),
                    category.trim(),
                    description == null ? "" : description.trim()
            );

            // Pass the new skill to the service layer for saving.
            skillService.addSkill(skill);

            // Pass a success message to the dashboard after redirecting.
            redirectAttributes.addFlashAttribute(
                    "success", "Skill added successfully.");

        } catch (IllegalArgumentException ex) {

            // Handles validation errors and duplicate-skill errors
            // thrown by the service layer.
            redirectAttributes.addFlashAttribute(
                    "error", ex.getMessage());

        } catch (DataIntegrityViolationException ex) {

            // Handles database constraint violations, such as a duplicate
            // skill name or another database integrity rule.
            redirectAttributes.addFlashAttribute(
                    "error",
                    "This skill already exists or violates a database rule.");
        }

        // Redirect back to the admin dashboard after processing.
        return "redirect:/admin/dashboard";
    }

    // Handles POST requests when an administrator deletes a skill.
    @PostMapping("/admin/skills/delete")
    public String deleteSkill(
            // Receives the ID of the skill selected for deletion.
            @RequestParam(required = false) Long skillId,
            RedirectAttributes redirectAttributes) {

        try {
            // Check that a skill ID was submitted.
            if (skillId == null) {
                throw new IllegalArgumentException(
                        "Please select a valid skill.");
            }

            // Pass the ID to the service layer to delete the skill.
            skillService.deleteSkill(skillId);

            // Display a success message after deletion.
            redirectAttributes.addFlashAttribute(
                    "success", "Skill deleted successfully.");

        } catch (DataIntegrityViolationException ex) {

            // Handles cases where the skill is still linked to students
            // or learning resources and cannot be deleted because of
            // database foreign-key constraints.
            redirectAttributes.addFlashAttribute(
                    "error",
                    "This skill is being used by students or learning resources. Remove those associations first.");

        } catch (IllegalArgumentException ex) {

            // Handles invalid skill IDs or other service-level errors.
            redirectAttributes.addFlashAttribute(
                    "error", ex.getMessage());
        }

        // Return to the admin dashboard.
        return "redirect:/admin/dashboard";
    }
}
