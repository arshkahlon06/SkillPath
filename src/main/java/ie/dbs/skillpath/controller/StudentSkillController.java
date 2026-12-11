
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.ProficiencyLevel;
import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.service.UserService;
import ie.dbs.skillpath.service.SkillService;
import ie.dbs.skillpath.service.StudentSkillService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentSkillController {

    private final StudentSkillService studentSkillService;
    private final SkillService skillService;
    private final UserService userService;

    public StudentSkillController(
            StudentSkillService studentSkillService,
            SkillService skillService,
            UserService userService) {

        this.studentSkillService = studentSkillService;
        this.skillService = skillService;
        this.userService = userService;
    }

    private User getLoggedInStudent(Authentication authentication) {
        return userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));
    }

    @PostMapping("/student/skills/add")
    public String addSkill(
            @RequestParam Long skillId,
            @RequestParam ProficiencyLevel proficiencyLevel,
            Authentication authentication) {

        User student = getLoggedInStudent(authentication);

        studentSkillService.addStudentSkill(
                student.getId(), skillId, proficiencyLevel);

        return "redirect:/student/dashboard";
    }

    @PostMapping("/student/skills/update")
    public String updateSkill(
            @RequestParam Long studentSkillId,
            @RequestParam ProficiencyLevel proficiencyLevel,
            Authentication authentication) {

        User student = getLoggedInStudent(authentication);

        studentSkillService.updateProficiency(
                studentSkillId, proficiencyLevel, student.getId());

        return "redirect:/student/dashboard";
    }

    @PostMapping("/student/skills/delete")
    public String deleteSkill(
            @RequestParam Long studentSkillId,
            Authentication authentication) {

        User student = getLoggedInStudent(authentication);

        studentSkillService.removeStudentSkill(
                studentSkillId, student.getId());

        return "redirect:/student/dashboard";
    }
}
