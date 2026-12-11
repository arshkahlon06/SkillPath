package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.service.SkillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillApiController {

    private final SkillService skillService;

    public SkillApiController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping
    public List<Skill> getAllSkills() {
        return skillService.getAllSkills();
    }
}