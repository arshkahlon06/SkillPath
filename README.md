# SkillPath – Student Skills Development Platform

## 1. About the Project

SkillPath is a web application I developed as part of my Advanced Web Development project. The main idea behind it is to give students a simple way to keep track of their technical skills, understand their current proficiency levels and find learning resources that can help them improve.

The application has two main user roles: students and administrators. Students can create an account, manage their own skills and view learning resources connected to the skills they have selected. Administrators have a separate dashboard where they can manage the skills catalogue and learning resources available on the platform.

I wanted the application to have a clear layout and be straightforward to use, while also demonstrating the backend concepts covered in the module.

## 2. What I Built

### Public Homepage and Account Registration

- Created a public landing page introducing SkillPath and its purpose.
- Added login and registration pages.
- Implemented registration validation, including required fields, email checks, password length and password confirmation.
- Prevented users from registering with an email address that already exists.
- New registrations are automatically assigned the STUDENT role.

### Student Dashboard

After logging in, students are taken to their own dashboard.

Students can:
- View their selected skills.
- Add skills from the available skills catalogue.
- Select and update their proficiency levels.
- Remove skills from their profile.
- View learning resources related to their selected skills.
- Log out securely.
- View their account information and saved skills on a dedicated profile page.

The learning resource recommendations are based on the skills recorded in the student's profile.

### Administrator Dashboard

Administrators have access to a separate dashboard.

They can:
- View the available skills.
- Add new skills to the catalogue.
- Delete skills that are no longer required, provided they are not still linked to students or learning resources.
- Add learning resources.
- Link resources to relevant skills.
- Delete learning resources.
- View registered users.

Student and administrator pages are protected separately, so users cannot access pages belonging to the other role.

## 3. Technologies and Tools

The following technologies were used during development:

- **Java 21:** Main programming language.
- **Spring Boot:** Backend application framework.
- **Spring MVC:** Handling web requests and controllers.
- **Spring Security:** Login, authentication and role-based access.
- **Spring Data JPA:** Working with database records.
- **Hibernate:** Mapping Java entities to database tables.
- **PostgreSQL:** Relational database.
- **Thymeleaf:** Generating the application's web pages.
- **HTML and CSS:** Building and styling the user interface.
- **Maven:** Managing project dependencies and builds.
- **JUnit 5 and Mockito:** Automated testing.
- **IntelliJ IDEA:** Main development environment.
- **Git and GitHub:** Version control and remote project hosting.

## 4. Project Structure

I organised the project into separate packages so that each part of the application has a clear responsibility.

- `config` – Application configuration and Spring Security setup.
- `controller` – Handles incoming requests and connects the user interface with the service layer.
- `entity` – Contains the Java classes representing database entities.
- `repository` – Handles database operations using Spring Data JPA.
- `service` – Contains the main application logic.
- `exception` – Contains custom exceptions and global exception handling.

The application also contains Thymeleaf templates under `templates` and static files such as CSS and images under `static`.

This structure makes the code easier to organise, understand and maintain.

## 5. Database Design

I used PostgreSQL for storing the application's data. The database is called `skillpath_db`.

The main database tables are:

| Table | Purpose |
|---|---|
| `users` | Stores student and administrator account information. |
| `skills` | Stores the skills available on the platform. |
| `student_skills` | Connects students to their selected skills and proficiency levels. |
| `learning_resources` | Stores learning resource details, including titles, descriptions, URLs and resource types. |
| `skill_resources` | Connects learning resources with the skills they are relevant to. |

There are several relationships between these tables. A student can select multiple skills, and the same skill can be selected by multiple students. Learning resources can also be associated with multiple skills.

I used JPA entity relationships to represent these connections in the Java application.

### Sample Database Data

The project includes a sample SQL script at `database/skillpath_sample_data.sql`. It contains example skills, learning resources and their relationships. The script can be executed against the `skillpath_db` PostgreSQL database to populate it with sample data.

## 6. Login and Application Security

Spring Security is used to manage authentication and access to different parts of the application.

There are two roles:

- `STUDENT`
- `ADMIN`

The application checks the logged-in user's role before allowing access to protected pages. Students can access the student dashboard, while administrators can access the administrator dashboard.

Passwords are encoded using BCrypt before being stored in the database. Registration is open to students, while administrator access is configured separately.

I also tested the access restrictions by attempting to access administrator pages using a student account and student pages using an administrator account. The application correctly prevented access.

## 7. REST API

Alongside the Thymeleaf pages, I implemented REST API endpoints that return data in JSON format.

The current endpoints are:

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/skills` | Returns the available skills. |
| GET | `/api/resources/{id}` | Returns a learning resource using its ID. |

I tested these endpoints using the HTTP Client available in IntelliJ IDEA.

I also tested what happens when a learning resource does not exist. The application returns an HTTP 404 response with a JSON error message instead of simply failing.

## 8. Validation, Error Handling and Logging

Validation was added to prevent users from submitting incomplete or invalid information.

For example, the application checks required fields when adding skills and learning resources. It also checks for duplicate skills and duplicate email addresses during registration.

I created a custom `ResourceNotFoundException` to handle cases where a requested learning resource cannot be found.

A `GlobalExceptionHandler` handles this exception and returns a structured error response.

I also added application logging to record important actions, including when a learning resource is created or deleted. These messages can be viewed in the application console.

## 9. Testing

I tested the main application features manually as well as using automated tests.

### Manual testing

The following functionality was tested:

- Registering a new student account.
- Logging in and logging out.
- Adding a skill to a student profile.
- Updating a skill's proficiency level.
- Removing a selected skill.
- Viewing recommended learning resources.
- Adding and deleting skills as an administrator.
- Adding and deleting learning resources.
- Checking that students cannot access administrator pages.
- Checking that administrators cannot access student pages.
- Testing registration and form validation.
- Testing the REST API and its error response for a missing resource.
- Opening the student profile page and checking the displayed account information.

### Automated testing

I created a `SkillServiceTest` class using JUnit 5 and Mockito.

It contains four tests:

1. `shouldAddNewSkillSuccessfully` – checks that a new skill can be added.
2. `shouldRejectDuplicateSkill` – checks that duplicate skills are rejected.
3. `shouldReturnAllSkills` – checks that all skills can be retrieved.
4. `shouldThrowExceptionWhenSkillNotFound` – checks the handling of a skill that does not exist.

I also kept the application context test in `SkillPathApplicationTests`.

**The latest full test run completed with five tests passing and no failures.**

## 10. Running the Application

### Requirements

- Java 21
- PostgreSQL
- IntelliJ IDEA or another Java IDE
- Maven

### Database configuration

Create a PostgreSQL database named:

`skillpath_db`

The application is configured to connect to PostgreSQL on:

`jdbc:postgresql://localhost:5432/skillpath_db`

The database username is configured as `skillpath_app`.

The database password is read through the `DB_PASSWORD` environment variable rather than being written directly into the application configuration.

### Starting the application

1. Open the SkillPath project in IntelliJ IDEA.
2. Make sure PostgreSQL is running.
3. Configure the `DB_PASSWORD` environment variable.
4. Allow Maven to load the project dependencies.
5. Run `SkillPathApplication.java`.
6. Open a browser and visit:

`http://localhost:8080`

## 11. Automated Test Execution

Tests can be run directly through IntelliJ IDEA by opening the test directory and selecting **Run All Tests**.

They can also be executed using Maven:

'.\mvnw.cmd test'

Make sure the database environment variable is configured when running the full test suite, as the application context test loads the Spring application.

## 12. Version Control – Git and GitHub

I used Git during development to keep track of changes made to the SkillPath project.

The project was initialised as a local Git repository inside the project folder. I added a `.gitignore` file to prevent unnecessary files, such as Maven build output, IDE settings, log files and environment-specific secrets, from being included in commits.

I created commits to record changes to the project. For example, the initial implementation was committed first, followed by another commit covering the SkillPath branding and dashboard styling.

The repository was also connected to GitHub as a remote repository, and the commits were pushed to the remote `master` branch.

GitHub repository:

https://github.com/arshkahlon06/SkillPath

## 13. Future Improvements

There are several features that could be added to SkillPath in the future, including:

- More detailed progress tracking for individual skills.
- Additional learning resource categories and filtering.
