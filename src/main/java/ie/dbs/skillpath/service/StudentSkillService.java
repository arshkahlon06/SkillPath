
package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.*;
import ie.dbs.skillpath.repository.StudentSkillRepository;
import ie.dbs.skillpath.repository.SkillRepository;
import ie.dbs.skillpath.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.List;

// Marks this class as a Spring service component.
// It contains the business logic for managing students' selected skills.
@Service
public class StudentSkillService {

    // Repositories provide access to the related database entities.
    private final StudentSkillRepository studentSkillRepository;
    private final SkillRepository skillRepository;
    private final UserRepository userRepository;

    // Constructor injection: Spring provides these repository dependencies.
    public StudentSkillService(
            StudentSkillRepository studentSkillRepository,
            SkillRepository skillRepository,
            UserRepository userRepository) {

        this.studentSkillRepository = studentSkillRepository;
        this.skillRepository = skillRepository;
        this.userRepository = userRepository;
    }

    // Adds a skill to a student's profile with a selected proficiency level.
    @Transactional
    public StudentSkill addStudentSkill(
            Long studentId, Long skillId,
            ProficiencyLevel proficiencyLevel) {

        // Check whether the student has already added this skill.
        // Prevents the same student from adding the same skill twice.
        if (studentSkillRepository
                .existsByStudentIdAndSkillId(studentId, skillId)) {
            throw new IllegalArgumentException(
                    "You have already added this skill."
            );
        }

        // Find the student in the database using their ID.
        // If the student does not exist, throw an exception.
        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found."));

        // Make sure the account belongs to a student, not an admin.
        if (student.getRole() != UserRole.STUDENT) {
            throw new IllegalArgumentException(
                    "Only student accounts can add skills."
            );
        }

        // Find the selected skill in the database.
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Skill not found."));

        // Create a StudentSkill object connecting the student and skill.
        // The proficiency level is stored for this specific student-skill pair.
        StudentSkill studentSkill =
                new StudentSkill(student, skill, proficiencyLevel);

        // Save the new student-skill relationship in the database.
        return studentSkillRepository.save(studentSkill);
    }

    // Retrieves all skills selected by a particular student.
    @Transactional(readOnly = true)
    public List<StudentSkill> getStudentSkills(Long studentId) {

        // Finds all StudentSkill records associated with this student ID.
        return studentSkillRepository.findByStudentId(studentId);
    }

    // Updates the proficiency level of a skill in a student's profile.
    @Transactional
    public StudentSkill updateProficiency(
            Long studentSkillId,
            ProficiencyLevel newLevel,
            Long studentId) {

        // Find the student's skill record using its ID.
        StudentSkill existing = studentSkillRepository.findById(studentSkillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student skill not found."));

        // Security check: make sure this skill record belongs to the
        // student making the request. This prevents changing another
        // student's proficiency level.
        if (!existing.getStudent().getId().equals(studentId)) {
            throw new IllegalArgumentException(
                    "You cannot update another student's skill.");
        }

        // Update the proficiency level to the newly selected value.
        existing.setProficiencyLevel(newLevel);

        // Save the updated record in the database.
        return studentSkillRepository.save(existing);
    }

    // Removes a skill from a student's profile.
    @Transactional
    public void removeStudentSkill(
            Long studentSkillId, Long studentId) {

        // Find the specific student-skill record.
        StudentSkill existing = studentSkillRepository.findById(studentSkillId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student skill not found."));

        // Check ownership before allowing deletion.
        // A student cannot delete another student's skill record.
        if (!existing.getStudent().getId().equals(studentId)) {
            throw new IllegalArgumentException(
                    "You cannot delete another student's skill.");
        }

        // Delete the student-skill relationship from the database.
        studentSkillRepository.delete(existing);
    }

    // Retrieves only the skill IDs belonging to a student.
    @Transactional(readOnly = true)
    public Set<Long> getStudentSkillIds(Long studentId) {

        // Returns the IDs as a Set, so duplicate skill IDs are not included.
        return studentSkillRepository.findSkillIdsByStudentId(studentId);
    }
}
