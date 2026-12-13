
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.entity.ProficiencyLevel;
import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.service.UserService;
import ie.dbs.skillpath.service.SkillService;
import ie.dbs.skillpath.service.StudentSkillService;
import ie.dbs.skillpath.service.LearningResourceService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Set;

/**
 * Handles the student dashboard and student profile pages.
 *
 * It retrieves the information needed by the student and
 * passes that information to the Thymeleaf templates.
 */
@Controller
public class StudentDashboardController {

    // Services used to retrieve student, skill and learning resource data.
    private final UserService userService;
    private final SkillService skillService;
    private final StudentSkillService studentSkillService;
    private final LearningResourceService learningResourceService;

    /**
     * Constructor injection.
     * Spring automatically provides the required service objects.
     */
    public StudentDashboardController(
            UserService userService,
            SkillService skillService,
            StudentSkillService studentSkillService,
            LearningResourceService learningResourceService) {

        this.userService = userService;
        this.skillService = skillService;
        this.studentSkillService = studentSkillService;
        this.learningResourceService = learningResourceService;
    }

    /**
     * Displays the student dashboard.
     *
     * Authentication identifies the currently logged-in user.
     * Model carries data from the controller to the Thymeleaf page.
     */
    @GetMapping("/student/dashboard")
    public String studentDashboard(
            Authentication authentication, Model model) {

        // Get the logged-in student's email and use it to find their account.
        User student = userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        // Retrieve every skill available in the system.
        List<Skill> allSkills = skillService.getAllSkills();

        // Get the IDs of skills the student has already selected.
        Set<Long> studentSkillIds =
                studentSkillService.getStudentSkillIds(student.getId());

        // Filter out skills the student already has.
        // This leaves only skills they can add to their profile.
        List<Skill> availableSkills = allSkills.stream()
                .filter(skill -> !studentSkillIds.contains(skill.getId()))
                .toList();

        // Pass the student's account details to the Thymeleaf page.
        model.addAttribute("student", student);

        // Pass the skills the student has already selected.
        model.addAttribute(
                "studentSkills",
                studentSkillService.getStudentSkills(student.getId())
        );

        // Pass the skills that are still available to add.
        model.addAttribute("availableSkills", availableSkills);

        // Pass all proficiency levels (Beginner, Intermediate, Advanced)
        // so the student can select their level for each skill.
        model.addAttribute(
                "proficiencyLevels",
                ProficiencyLevel.values()
        );

        // Retrieve and pass learning resources recommended for this student.
        model.addAttribute(
                "recommendedResources",
                learningResourceService.getRecommendedResources(student.getId())
        );

        // Render the student-dashboard.html Thymeleaf template.
        return "student-dashboard";

    }

    /**
     * Displays the student's profile page.
     */
    @GetMapping("/student/profile")
    public String studentProfile(
            Authentication authentication, Model model) {

        // Identify the currently logged-in student using their email.
        User student = userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        // Pass the student's account details to the profile page.
        model.addAttribute("student", student);

        // Retrieve and pass the student's saved skills.
        model.addAttribute(
                "studentSkills",
                studentSkillService.getStudentSkills(student.getId())
        );

        // Render the student-profile.html Thymeleaf template.
        return "student-profile";
    }
}
