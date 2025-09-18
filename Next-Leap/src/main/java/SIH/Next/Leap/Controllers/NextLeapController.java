package SIH.Next.Leap.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NextLeapController {
    @GetMapping("/home")
    String landingPage(){
        return "Find your Path here..." ;
    }
    @GetMapping("/Resources")
    String resources(){
        return "Resources" ;
    }
}