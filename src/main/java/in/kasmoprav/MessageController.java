package in.kasmoprav;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MessageController {

	
	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg() {
	return "Welcome to Ashok It";
	}
	
	
	@GetMapping("/greet")
	public String getGreetMessage(Model model) {
	    model.addAttribute("msg", "Good Evening");
	    return "index"; // ✅ Spring will look for index.html inside templates/
	}

}
