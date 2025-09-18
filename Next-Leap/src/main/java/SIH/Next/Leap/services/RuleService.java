package SIH.Next.Leap.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.*;

@Service
public class RuleService {

    private JsonNode courseData;

    public RuleService() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream input = getClass().getResourceAsStream("/courses.json");
            courseData = mapper.readTree(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> suggestCareer(String gradeGroup, String degree, List<String> interests, List<String> skills) {
        List<String> suggestions = new ArrayList<>();

        if (courseData == null || !courseData.has(gradeGroup)) return List.of("No data for selected grade group!");

        JsonNode courses = courseData.get(gradeGroup);

        int bestScore = -1;
        Map<String, Integer> courseScores = new HashMap<>();

        Iterator<String> courseNames = courses.fieldNames();
        while (courseNames.hasNext()) {
            String course = courseNames.next();
            JsonNode details = courses.get(course);

            int score = 0;

            // Rule: Degree filter (if given, must match)
            if (degree != null && !degree.isBlank() && !course.toLowerCase().contains(degree.toLowerCase())) {
                continue;
            }

            // Rule: Interest matches
            for (String interest : interests) {
                if (details.get("interests").toString().toLowerCase().contains(interest.toLowerCase())) {
                    score += 2; // higher weight
                }
            }

            // Rule: Skill matches
            for (String skill : skills) {
                if (details.get("skills").toString().toLowerCase().contains(skill.toLowerCase())) {
                    score += 1;
                }
            }

            if (score > 0) {
                courseScores.put(course, score);
                bestScore = Math.max(bestScore, score);
            }
        }

        // Collect only best-scoring courses
        for (Map.Entry<String, Integer> entry : courseScores.entrySet()) {
            if (entry.getValue() == bestScore) {
                JsonNode details = courses.get(entry.getKey());
                suggestions.add(entry.getKey() + " → Careers: " + details.get("careers"));
            }
        }

        return suggestions.isEmpty() ? List.of("No exact match, explore more courses!") : suggestions;
    }

}
