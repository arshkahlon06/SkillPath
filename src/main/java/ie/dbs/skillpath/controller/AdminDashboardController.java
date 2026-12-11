
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.LearningResource;
import ie.dbs.skillpath.service.SkillService;
import ie.dbs.skillpath.service.LearningResourceService;
import ie.dbs.skillpath.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminDashboardController {

    private final SkillService skillService;
    private final LearningResourceService resourceService;
    private final UserService userService;

    public AdminDashboardController(
            SkillService skillService,
            LearningResourceService resourceService,
            UserService userService) {

        this.skillService = skillService;
        this.resourceService = resourceService;
        this.userService = userService;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("skills", skillService.getAllSkills());
        model.addAttribute("resources", resourceService.getAllResources());
        model.addAttribute("users", userService.getAllUsers());

        return "admin-dashboard";
    }

    @PostMapping("/admin/resources/add")
    public String addResource(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String resourceUrl,
            @RequestParam String resourceType,
            @RequestParam Long skillId,
            RedirectAttributes redirectAttributes) {

        try {
            LearningResource resource = new LearningResource(
                    title, description, resourceUrl, resourceType
            );

            LearningResource savedResource =
                    resourceService.addResource(resource);

            resourceService.linkResourceToSkill(
                    savedResource.getId(), skillId
            );

            redirectAttributes.addFlashAttribute(
                    "success", "Learning resource added successfully."
            );

        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute(
                    "error", exception.getMessage()
            );
        }

        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/resources/delete")
    public String deleteResource(
            @RequestParam Long resourceId,
            RedirectAttributes redirectAttributes) {

        try {
            resourceService.deleteResource(resourceId);

            redirectAttributes.addFlashAttribute(
                    "success", "Learning resource deleted successfully."
            );

        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute(
                    "error", exception.getMessage()
            );
        }

        return "redirect:/admin/dashboard";
    }
}
