package springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Test {

    @RequestMapping("/")
    @ResponseBody
    public String home() {
        return "Hello World - Controller is working!";
    }
    
    // Keep your original method too
    @RequestMapping("/home")
    public String homeJsp() {
        return "index";
    }
}