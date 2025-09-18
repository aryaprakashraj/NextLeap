package SIH.Next.Leap.Controllers;

import SIH.Next.Leap.services.JsonLoaderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class CourseController {
    private final JsonLoaderService jsonLoaderService;

    public CourseController(JsonLoaderService jsonLoaderService) {
        this.jsonLoaderService = jsonLoaderService;
    }

    @GetMapping("/courses")
    public Map<String, List<String>> getCourses() throws IOException {
        return jsonLoaderService.getCourses();
    }
}
