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

@ExtendWith(MockitoExtension.class)
class SkillServiceTest {

    @Mock
    private SkillRepository skillRepository;

    @InjectMocks
    private SkillService skillService;


    @Test
    void shouldAddNewSkillSuccessfully() {

        Skill skill = new Skill(
                "Java",
                "Programming",
                "Java programming language"
        );

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(false);

        when(skillRepository.save(skill))
                .thenReturn(skill);

        Skill savedSkill = skillService.addSkill(skill);

        assertNotNull(savedSkill);
        assertEquals("Java", savedSkill.getSkillName());

        verify(skillRepository).save(skill);
    }
    @Test
    void shouldRejectDuplicateSkill() {

        Skill skill = new Skill(
                "Java",
                "Programming",
                "Java programming language"
        );

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> skillService.addSkill(skill)
        );

        assertEquals("This skill already exists.", exception.getMessage());

        verify(skillRepository, never()).save(any(Skill.class));
    }
    @Test
    void shouldReturnAllSkills() {

        Skill java = new Skill(
                "Java", "Programming", "Java language"
        );

        Skill python = new Skill(
                "Python", "Programming", "Python language"
        );

        List<Skill> skills = List.of(java, python);

        when(skillRepository.findAll()).thenReturn(skills);

        List<Skill> result = skillService.getAllSkills();

        assertEquals(2, result.size());
        assertEquals("Java", result.get(0).getSkillName());
        assertEquals("Python", result.get(1).getSkillName());

        verify(skillRepository).findAll();
    }
    @Test
    void shouldThrowExceptionWhenSkillNotFound() {

        when(skillRepository.findById(999L))
                .thenReturn(java.util.Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> skillService.getSkillById(999L)
        );

        assertEquals("Skill not found.", exception.getMessage());

        verify(skillRepository).findById(999L);
    }

}


