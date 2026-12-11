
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

@Controller
public class StudentDashboardController {

    private final UserService userService;
    private final SkillService skillService;
    private final StudentSkillService studentSkillService;
    private final LearningResourceService learningResourceService;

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

    @GetMapping("/student/dashboard")
    public String studentDashboard(
            Authentication authentication, Model model) {

        User student = userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        List<Skill> allSkills = skillService.getAllSkills();

        Set<Long> studentSkillIds =
                studentSkillService.getStudentSkillIds(student.getId());

        List<Skill> availableSkills = allSkills.stream()
                .filter(skill -> !studentSkillIds.contains(skill.getId()))
                .toList();

        model.addAttribute("student", student);

        model.addAttribute(
                "studentSkills",
                studentSkillService.getStudentSkills(student.getId())
        );

        model.addAttribute("availableSkills", availableSkills);

        model.addAttribute(
                "proficiencyLevels",
                ProficiencyLevel.values()
        );

        model.addAttribute(
                "recommendedResources",
                learningResourceService.getRecommendedResources(student.getId())
        );

        return "student-dashboard";

    }

    @GetMapping("/student/profile")
    public String studentProfile(
            Authentication authentication, Model model) {

        User student = userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        model.addAttribute("student", student);

        model.addAttribute(
                "studentSkills",
                studentSkillService.getStudentSkills(student.getId())
        );

        return "student-profile";
    }}
