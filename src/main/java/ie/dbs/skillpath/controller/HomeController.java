
package ie.dbs.skillpath.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**Handles requests for the public SkillPath homepage.*/
@Controller
public class HomeController {

    /**Displays the homepage when a visitor opens the root URL.*/
    @GetMapping("/")
    public String showHomePage() {
        return "home";
    }
}

