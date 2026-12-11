
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.service.SkillService;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminSkillController {

    private final SkillService skillService;

    public AdminSkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping("/admin/skills/add")
    public String addSkill(
            @RequestParam(required = false) String skillName,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {

        try {
            if (skillName == null || skillName.isBlank()) {
                throw new IllegalArgumentException(
                        "Skill name is required.");
            }

            if (skillName.trim().length() > 100) {
                throw new IllegalArgumentException(
                        "Skill name cannot exceed 100 characters.");
            }

            if (category == null || category.isBlank()) {
                throw new IllegalArgumentException(
                        "Skill category is required.");
            }

            if (category.trim().length() > 100) {
                throw new IllegalArgumentException(
                        "Category cannot exceed 100 characters.");
            }

            if (description != null && description.trim().length() > 500) {
                throw new IllegalArgumentException(
                        "Description cannot exceed 500 characters.");
            }

            Skill skill = new Skill(
                    skillName.trim(),
                    category.trim(),
                    description == null ? "" : description.trim()
            );

            skillService.addSkill(skill);

            redirectAttributes.addFlashAttribute(
                    "success", "Skill added successfully.");

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "error", ex.getMessage());

        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "This skill already exists or violates a database rule.");
        }

        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/skills/delete")
    public String deleteSkill(
            @RequestParam(required = false) Long skillId,
            RedirectAttributes redirectAttributes) {

        try {
            if (skillId == null) {
                throw new IllegalArgumentException(
                        "Please select a valid skill.");
            }

            skillService.deleteSkill(skillId);

            redirectAttributes.addFlashAttribute(
                    "success", "Skill deleted successfully.");

        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "This skill is being used by students or learning resources. Remove those associations first.");

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "error", ex.getMessage());
        }

        return "redirect:/admin/dashboard";
    }
}
