package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.LearningResource;
import ie.dbs.skillpath.service.LearningResourceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resources")
public class LearningResourceApiController {

    private final LearningResourceService resourceService;

    public LearningResourceApiController(
            LearningResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping("/{id}")
    public LearningResource getResourceById(@PathVariable Long id) {
        return resourceService.getResourceById(id);
    }
}