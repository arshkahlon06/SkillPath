
package ie.dbs.skillpath;

import ie.dbs.skillpath.entity.Skill;
import ie.dbs.skillpath.repository.SkillRepository;
import ie.dbs.skillpath.service.SkillService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;

/**
 * Unit tests for the SkillService class.
 *
 * Mockito is used to create a fake repository so that
 * SkillService can be tested independently.
 */
@ExtendWith(MockitoExtension.class)
class SkillServiceTest {

    // Creates a mock (fake) version of SkillRepository.
    // This prevents the tests from accessing the real database.
    @Mock
    private SkillRepository skillRepository;

    // Creates the actual SkillService being tested.
    // Mockito automatically injects the mock repository into it.
    @InjectMocks
    private SkillService skillService;


    /**
     * Test 1: Checks whether a new skill can be added successfully.
     */
    @Test
    void shouldAddNewSkillSuccessfully() {

        // Create a sample Skill object for the test.
        Skill skill = new Skill(
                "Java",
                "Programming",
                "Java programming language"
        );

        // Simulate that Java does not already exist in the repository.
        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(false);

        // Simulate saving the skill and returning the saved object.
        when(skillRepository.save(skill))
                .thenReturn(skill);

        // Call the actual service method being tested.
        Skill savedSkill = skillService.addSkill(skill);

        // Check that the returned skill is not null.
        assertNotNull(savedSkill);

        // Check that the saved skill has the expected name.
        assertEquals("Java", savedSkill.getSkillName());

        // Verify that the repository's save method was called.
        verify(skillRepository).save(skill);
    }

    /**
     * Test 2: Checks whether duplicate skills are rejected.
     */
    @Test
    void shouldRejectDuplicateSkill() {

        // Create a skill that will be used in the test.
        Skill skill = new Skill(
                "Java",
                "Programming",
                "Java programming language"
        );

        // Simulate that Java already exists in the repository.
        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(true);

        // Check that adding a duplicate skill throws an exception.
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> skillService.addSkill(skill)
        );

        // Check that the exception contains the expected message.
        assertEquals("This skill already exists.", exception.getMessage());

        // Verify that save() was never called because duplicates are rejected.
        verify(skillRepository, never()).save(any(Skill.class));
    }

    /**
     * Test 3: Checks whether all skills can be retrieved.
     */
    @Test
    void shouldReturnAllSkills() {

        // Create two sample skills.
        Skill java = new Skill(
                "Java", "Programming", "Java language"
        );

        Skill python = new Skill(
                "Python", "Programming", "Python language"
        );

        // Create a sample list containing both skills.
        List<Skill> skills = List.of(java, python);

        // Simulate the repository returning this list.
        when(skillRepository.findAll()).thenReturn(skills);

        // Call the service method to retrieve all skills.
        List<Skill> result = skillService.getAllSkills();

        // Check that exactly two skills were returned.
        assertEquals(2, result.size());

        // Check that the first skill is Java.
        assertEquals("Java", result.get(0).getSkillName());

        // Check that the second skill is Python.
        assertEquals("Python", result.get(1).getSkillName());

        // Verify that the repository's findAll() method was called.
        verify(skillRepository).findAll();
    }

    /**
     * Test 4: Checks how the service handles a skill that does not exist.
     */
    @Test
    void shouldThrowExceptionWhenSkillNotFound() {

        // Simulate searching for ID 999 and finding no matching skill.
        when(skillRepository.findById(999L))
                .thenReturn(java.util.Optional.empty());

        // Check that requesting a missing skill throws an exception.
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> skillService.getSkillById(999L)
        );

        // Check that the exception has the expected message.
        assertEquals("Skill not found.", exception.getMessage());

        // Verify that the repository was searched using ID 999.
        verify(skillRepository).findById(999L);
    }

}
