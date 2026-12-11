
package ie.dbs.skillpath.controller;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        fullName = fullName.trim();
        email = email.trim().toLowerCase();

        if (fullName.isBlank() || email.isBlank()
                || password.isBlank()) {
            model.addAttribute("error", "All fields are required.");
            return "register";
        }

        if (password.length() < 8) {
            model.addAttribute("error",
                    "Password must contain at least 8 characters.");
            return "register";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }

        if (userService.emailExists(email)) {
            model.addAttribute("error",
                    "An account with this email already exists.");
            return "register";
        }

        User user = new User(fullName, email);
        userService.registerUser(user, password);

        return "redirect:/login?registered";
    }
}
