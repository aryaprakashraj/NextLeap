package SIH.Next.Leap.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import SIH.Next.Leap.model.QuizQuestion;

@Service
public class JsonLoaderService {

    private final ObjectMapper mapper = new ObjectMapper();

    private <T> T loadJson(String fileName, TypeReference<T> typeReference) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("data/" + fileName);
        return mapper.readValue(is, typeReference);
    }

    public List<QuizQuestion> getQuiz() throws IOException {
        return loadJson("quiz.json", new TypeReference<List<QuizQuestion>>() {});
    }

    public Map<String, List<String>> getCourses() throws IOException {
        return loadJson("courses.json", new TypeReference<Map<String, List<String>>>() {});
    }

}
