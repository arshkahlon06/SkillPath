
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.LearningResource;
import ie.dbs.skillpath.service.LearningResourceService;
import org.springframework.web.bind.annotation.*;

/**
 * Handles REST API requests related to learning resources.
 *
 * Unlike a normal @Controller, @RestController returns data directly
 * as a response instead of rendering a Thymeleaf page.
 */
@RestController

// All endpoints in this controller start with /api/resources.
@RequestMapping("/api/resources")
public class LearningResourceApiController {

    // Service responsible for retrieving learning resource data.
    private final LearningResourceService resourceService;

    /**
     * Constructor injection.
     * Spring automatically provides the LearningResourceService object.
     */
    public LearningResourceApiController(
            LearningResourceService resourceService) {
        this.resourceService = resourceService;
    }

    /**
     * Retrieves one learning resource using its ID.
     *
     * @GetMapping("/{id}") handles GET requests such as /api/resources/1.
     * @PathVariable takes the ID from the URL and stores it in the id parameter.
     *
     * The controller passes the request to the service layer.
     * The service retrieves the resource, which is returned as JSON.
     */
    @GetMapping("/{id}")
    public LearningResource getResourceById(@PathVariable Long id) {
        return resourceService.getResourceById(id);
    }
}
