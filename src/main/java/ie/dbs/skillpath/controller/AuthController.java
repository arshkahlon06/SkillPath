
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Marks this class as a Spring MVC controller.
// It handles incoming web requests and returns Thymeleaf view names.
@Controller
public class AuthController {

    // UserService handles the registration business logic.
    // The controller delegates the actual registration work to this service.
    private final UserService userService;

    // Constructor injection: Spring automatically provides the UserService bean.
    // This is an example of Dependency Injection.
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // GET request: displays the login page.
    // Returning "login" tells Thymeleaf to render login.html.
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // GET request: displays the registration page.
    // Returning "register" tells Thymeleaf to render register.html.
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // POST request: receives the registration form submission.
    // RequestParam extracts the submitted form values.
    // Model allows us to send information, such as error messages, to the view.
    @PostMapping("/register")
    public String register(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        // Removes unnecessary spaces from the name and email.
        // Converts email to lowercase for consistent handling.
        fullName = fullName.trim();
        email = email.trim().toLowerCase();

        // Checks that the required fields are not empty.
        // If validation fails, return to the registration page with an error.
        if (fullName.isBlank() || email.isBlank()
                || password.isBlank()) {
            model.addAttribute("error", "All fields are required.");
            return "register";
        }

        // Checks that the password has at least 8 characters.
        if (password.length() < 8) {
            model.addAttribute("error",
                    "Password must contain at least 8 characters.");
            return "register";
        }

        // Checks whether the password and confirmation match.
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }

        // Checks whether an account already exists with this email.
        if (userService.emailExists(email)) {
            model.addAttribute("error",
                    "An account with this email already exists.");
            return "register";
        }

        // Creates a new User object using the validated name and email.
        User user = new User(fullName, email);

        // Delegates registration to UserService.
        // The service handles the remaining registration logic.
        userService.registerUser(user, password);

        // Redirects the user to the login page after successful registration.
        return "redirect:/login?registered";
    }
}
