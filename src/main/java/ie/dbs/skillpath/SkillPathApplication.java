
package ie.dbs.skillpath;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class of the SkillPath application.
 *
 * It is the starting point when the application is launched.
 */
@SpringBootApplication
public class SkillPathApplication {

	/**
	 * Main method - Java starts executing the application here.
	 *
	 * SpringApplication.run() starts the Spring Boot application,
	 * creates the Spring application context and initialises the components.
	 */
	public static void main(String[] args) {

		SpringApplication.run(SkillPathApplication.class, args);
	}
}
