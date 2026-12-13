
package ie.dbs.skillpath;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests the basic startup of the SkillPath application.
 *
 * @SpringBootTest loads the Spring application context
 * for testing purposes.
 */
@SpringBootTest
class SkillPathApplicationTests {

    /**
     * Checks whether the Spring application context loads successfully.
     *
     * @Test tells JUnit that this method is a test.
     *
     * If the application context cannot start, the test fails.
     * If it starts successfully, the test passes.
     */
    @Test
    void contextLoads() {
        // No code is needed here.
        // The test passes if the Spring context loads without errors.
    }

}
