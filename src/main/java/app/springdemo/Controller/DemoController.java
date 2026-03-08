package app.springdemo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class DemoController {

    @GetMapping("/")
    public String Home(Model model) {
        model.addAttribute("message", "Hello World");
        return "Home";
    }
}
