package com.raven.springbootmanytomany.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.raven.springbootmanytomany.dto.Investment;
import com.raven.springbootmanytomany.dto.Suggestion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ChatGptService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    private final WebClient webClient;

    public ChatGptService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public List<Investment> askAndParseInvestments(String text) {

        text = askChatGpt(text);

        String prompt = "Hãy đọc đoạn text sau và trả về JSON array, \n" +
                "    mỗi phần tử gồm:\n" +
                "    - name: string\n" +
                "    - attribute: string\n" +
                "    - rate: string\n" +
                "    Không giải thích gì thêm, chỉ trả về JSON thuần." +
                "Text:" +  text;

        String jsonResponse = askChatGpt(prompt);

        return null;
//        return extractAndParse(jsonResponse);
    }

    public List<Suggestion> askSuggestion(String text) {
        text += "Hãy trả về JSON array, \n" +
                "    mỗi phần tử gồm:\n" +
                "    - name: string là tên kiến thức tôi cần tìm hiểu\n" +
                "    - attribute: string là đặc điểm của kiến thức đó với dự án\n" +
                "    Không giải thích gì thêm, chỉ trả về JSON thuần.";
        text = askChatGpt(text);

        return extractAndParse(text);
    }

    public static List<Suggestion> extractAndParse(String rawText) {
        try {
            // Tìm vị trí bắt đầu và kết thúc của JSON array
            int start = rawText.indexOf("[");
            int end = rawText.lastIndexOf("]") + 1;

            if (start == -1 || end == -1) {
                throw new RuntimeException("Không tìm thấy JSON array trong chuỗi");
            }

            String json = rawText.substring(start, end);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<Suggestion>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi cắt và parse JSON", e);
        }
    }


    public String askChatGpt(String question) {

        Map<String, Object> requestBody = Map.of(
                "model", "gpt-4o-mini", // hoặc gpt-4o / gpt-3.5-turbo
                "messages", new Object[]{
                        Map.of("role", "user", "content", question)
                },
                "temperature", 0.7
        );

        Map<String, Object> response = webClient.post()
                .uri(apiUrl)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        // Lấy text từ JSON trả về
        if (response != null) {
            var choices = (java.util.List<Map<String, Object>>) response.get("choices");
            if (choices != null && !choices.isEmpty()) {
                var message = (Map<String, Object>) choices.get(0).get("message");

                return (String) message.get("content");
            }
        }
        return "No response from ChatGPT";
    }

    public static List<Investment> parseInvestments(String text) {
        List<Investment> investments = new ArrayList<>();

        // Regex để bắt các khối ### <số>. <tên>
        Pattern blockPattern = Pattern.compile(
                "###\\s*\\d+\\.\\s*(.*?)\\n- \\*\\*Đặc điểm của khoản đầu tư\\*\\*: (.*?)\\n- \\*\\*Lợi nhuận kỳ vọng\\*\\*: (.*?)(?=\\n###|$)",
                Pattern.DOTALL
        );
        Matcher matcher = blockPattern.matcher(text);

        while (matcher.find()) {
            String name = matcher.group(1).trim();
            String attribute = matcher.group(2).trim();
            String rate = matcher.group(3).trim();

            investments.add(new Investment(name, attribute, rate));
        }

        return investments;
    }
}
