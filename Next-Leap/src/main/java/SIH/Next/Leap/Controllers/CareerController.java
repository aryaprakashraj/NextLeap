package SIH.Next.Leap.Controllers;

import SIH.Next.Leap.services.RuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CareerController {

    private final RuleService ruleService;

    public CareerController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @PostMapping("/suggest")
    public List<String> suggestCareer(@RequestBody Map<String, Object> input) {
        String gradeGroup = (String) input.get("gradeGroup");
        String degree = (String) input.get("degree");
        List<String> interests = (List<String>) input.get("interests");
        List<String> skills = (List<String>) input.get("skills");

        return ruleService.suggestCareer(gradeGroup, degree, interests, skills);
    }
}
