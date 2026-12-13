
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.LearningResource;
import ie.dbs.skillpath.service.SkillService;
import ie.dbs.skillpath.service.LearningResourceService;
import ie.dbs.skillpath.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Handles admin dashboard requests and connects the view with service-layer logic.
@Controller
public class AdminDashboardController {

    // Services used to manage skills, learning resources and users.
    private final SkillService skillService;
    private final LearningResourceService resourceService;
    private final UserService userService;

    // Constructor injection: Spring provides the required service objects.
    public AdminDashboardController(
            SkillService skillService,
            LearningResourceService resourceService,
            UserService userService) {

        this.skillService = skillService;
        this.resourceService = resourceService;
        this.userService = userService;
    }

    // Handles GET requests to display the admin dashboard.
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        // Retrieve all skills from the database and add them to the view.
        model.addAttribute("skills", skillService.getAllSkills());

        // Retrieve all learning resources and make them available to Thymeleaf.
        model.addAttribute("resources", resourceService.getAllResources());

        // Retrieve all registered users for the admin user list.
        model.addAttribute("users", userService.getAllUsers());

        // Returns the admin-dashboard.html Thymeleaf template.
        return "admin-dashboard";
    }

    // Handles POST requests to add a new learning resource.
    @PostMapping("/admin/resources/add")
    public String addResource(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String resourceUrl,
            @RequestParam String resourceType,
            @RequestParam Long skillId,
            RedirectAttributes redirectAttributes) {

        try {
            // Create a new LearningResource object using the submitted form data.
            LearningResource resource = new LearningResource(
                    title, description, resourceUrl, resourceType
            );

            // Save the learning resource and retrieve the saved entity.
            // Saving first gives us its generated database ID.
            LearningResource savedResource =
                    resourceService.addResource(resource);

            // Connect the newly created resource to the selected skill.
            resourceService.linkResourceToSkill(
                    savedResource.getId(), skillId
            );

            // Pass a success message to the dashboard after the redirect.
            redirectAttributes.addFlashAttribute(
                    "success", "Learning resource added successfully."
            );

        } catch (IllegalArgumentException exception) {

            // If the service throws an IllegalArgumentException,
            // pass its message to the dashboard as an error.
            redirectAttributes.addFlashAttribute(
                    "error", exception.getMessage()
            );
        }

        // Redirect back to the dashboard after processing the form.
        return "redirect:/admin/dashboard";
    }

    // Handles POST requests to delete a learning resource.
    @PostMapping("/admin/resources/delete")
    public String deleteResource(
            @RequestParam Long resourceId,
            RedirectAttributes redirectAttributes) {

        try {
            // Delete the selected resource using its ID.
            resourceService.deleteResource(resourceId);

            // Display a success message after deletion.
            redirectAttributes.addFlashAttribute(
                    "success", "Learning resource deleted successfully."
            );

        } catch (IllegalArgumentException exception) {

            // Display the exception message if deletion fails.
            redirectAttributes.addFlashAttribute(
                    "error", exception.getMessage()
            );
        }

        // Return to the admin dashboard.
        return "redirect:/admin/dashboard";
    }
}
