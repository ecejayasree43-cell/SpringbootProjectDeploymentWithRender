package in.main.control;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

	@GetMapping("/mytask")  
	  public String getTask() {        
	return "App running successfully by Dockerization !";    
	}
}
