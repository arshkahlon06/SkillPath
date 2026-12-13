
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.ProficiencyLevel;
import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.service.UserService;
import ie.dbs.skillpath.service.SkillService;
import ie.dbs.skillpath.service.StudentSkillService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * Handles actions performed by students on their selected skills.
 *
 * It processes form submissions and delegates the actual operations
 * to the service layer.
 */
@Controller
public class StudentSkillController {

    // Services required to manage student skills and identify the student.
    private final StudentSkillService studentSkillService;
    private final SkillService skillService;
    private final UserService userService;

    /**
     * Constructor injection.
     * Spring automatically provides the required service objects.
     */
    public StudentSkillController(
            StudentSkillService studentSkillService,
            SkillService skillService,
            UserService userService) {

        this.studentSkillService = studentSkillService;
        this.skillService = skillService;
        this.userService = userService;
    }

    /**
     * Finds the currently logged-in student.
     *
     * Authentication provides the email of the logged-in user.
     * The email is used to retrieve their User account.
     */
    private User getLoggedInStudent(Authentication authentication) {
        return userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));
    }

    /**
     * Adds a skill to the student's profile.
     *
     * @PostMapping handles the form submission.
     * @RequestParam receives the skill ID and selected proficiency level.
     */
    @PostMapping("/student/skills/add")
    public String addSkill(
            @RequestParam Long skillId,
            @RequestParam ProficiencyLevel proficiencyLevel,
            Authentication authentication) {

        // Identify which student is performing this action.
        User student = getLoggedInStudent(authentication);

        // Delegate adding the skill to the service layer.
        studentSkillService.addStudentSkill(
                student.getId(), skillId, proficiencyLevel);

        // Return the student to their dashboard after the operation.
        return "redirect:/student/dashboard";
    }

    /**
     * Updates the proficiency level of an existing student skill.
     */
    @PostMapping("/student/skills/update")
    public String updateSkill(
            @RequestParam Long studentSkillId,
            @RequestParam ProficiencyLevel proficiencyLevel,
            Authentication authentication) {

        // Identify the currently logged-in student.
        User student = getLoggedInStudent(authentication);

        // Update the proficiency level.
        // The student ID is also passed so the service can check ownership.
        studentSkillService.updateProficiency(
                studentSkillId, proficiencyLevel, student.getId());

        return "redirect:/student/dashboard";
    }

    /**
     * Removes a skill from the student's profile.
     */
    @PostMapping("/student/skills/delete")
    public String deleteSkill(
            @RequestParam Long studentSkillId,
            Authentication authentication) {

        // Identify the currently logged-in student.
        User student = getLoggedInStudent(authentication);

        // Remove the selected skill, passing the student ID
        // so the service can verify that the skill belongs to them.
        studentSkillService.removeStudentSkill(
                studentSkillId, student.getId());

        return "redirect:/student/dashboard";
    }
}
