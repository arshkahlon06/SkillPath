package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.*;
import ie.dbs.skillpath.repository.StudentSkillRepository;
import ie.dbs.skillpath.repository.SkillRepository;
import ie.dbs.skillpath.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Set;

import java.util.List;

@Service
public class StudentSkillService {

    private final StudentSkillRepository studentSkillRepository;
    private final SkillRepository skillRepository;
    private final UserRepository userRepository;

    public StudentSkillService(
            StudentSkillRepository studentSkillRepository,
            SkillRepository skillRepository,
            UserRepository userRepository) {

        this.studentSkillRepository = studentSkillRepository;
        this.skillRepository = skillRepository;
        this.userRepository = userRepository;
    }

    // Add a skill to a student's profile.
    @Transactional
    public StudentSkill addStudentSkill(
            Long studentId, Long skillId,
            ProficiencyLevel proficiencyLevel) {

        if (studentSkillRepository
                .existsByStudentIdAndSkillId(studentId, skillId)) {
            throw new IllegalArgumentException(
                    "You have already added this skill."
            );
        }

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        if (student.getRole() != UserRole.STUDENT) {
            throw new IllegalArgumentException(
                    "Only student accounts can add skills."
            );
        }

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Skill not found."));

        StudentSkill studentSkill =
                new StudentSkill(student, skill, proficiencyLevel);

        return studentSkillRepository.save(studentSkill);
    }

    // View all skills belonging to a student.
    @Transactional(readOnly = true)
    public List<StudentSkill> getStudentSkills(Long studentId) {
        return studentSkillRepository.findByStudentId(studentId);
    }

    // Update a student's proficiency level.

    @Transactional
    public StudentSkill updateProficiency(
            Long studentSkillId,
            ProficiencyLevel newLevel,
            Long studentId) {

        StudentSkill existing = studentSkillRepository.findById(studentSkillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student skill not found."));

        if (!existing.getStudent().getId().equals(studentId)) {
            throw new IllegalArgumentException(
                    "You cannot update another student's skill.");
        }

        existing.setProficiencyLevel(newLevel);
        return studentSkillRepository.save(existing);
    }

    // Remove a skill from a student's profile.

    @Transactional
    public void removeStudentSkill(
            Long studentSkillId, Long studentId) {

        StudentSkill existing = studentSkillRepository.findById(studentSkillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student skill not found."));

        if (!existing.getStudent().getId().equals(studentId)) {
            throw new IllegalArgumentException(
                    "You cannot delete another student's skill.");
        }

        studentSkillRepository.delete(existing);
    }

    @Transactional(readOnly = true)
    public Set<Long> getStudentSkillIds(Long studentId) {
        return studentSkillRepository.findSkillIdsByStudentId(studentId);
    }

}