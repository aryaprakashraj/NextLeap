package SIH.Next.Leap.Controllers;

import SIH.Next.Leap.model.QuizQuestion;
import SIH.Next.Leap.services.JsonLoaderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
public class QuizController {
    private final JsonLoaderService jsonLoaderService;

    public QuizController(JsonLoaderService jsonLoaderService) {
        this.jsonLoaderService = jsonLoaderService;
    }

    @GetMapping("/quiz")
    public List<QuizQuestion> getQuiz() throws IOException {
        return jsonLoaderService.getQuiz();
    }
}
