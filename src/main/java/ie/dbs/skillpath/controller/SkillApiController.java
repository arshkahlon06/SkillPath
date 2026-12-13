
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.service.SkillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Handles REST API requests related to skills.
 *
 * This controller provides skill data directly as JSON
 * instead of displaying a Thymeleaf page.
 */
@RestController

// All API endpoints in this controller start with /api/skills.
@RequestMapping("/api/skills")
public class SkillApiController {

    // Service responsible for handling skill-related business logic.
    private final SkillService skillService;

    /**
     * Constructor injection.
     * Spring automatically provides the SkillService object.
     */
    public SkillApiController(SkillService skillService) {
        this.skillService = skillService;
    }

    /**
     * Retrieves all skills from the database.
     *
     * @GetMapping handles GET requests to /api/skills.
     * The service retrieves the skills and returns them as a List.
     * Spring automatically converts the list into JSON.
     */
    @GetMapping
    public List<Skill> getAllSkills() {
        return skillService.getAllSkills();
    }
}
