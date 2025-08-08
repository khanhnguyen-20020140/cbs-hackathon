package com.raven.springbootmanytomany.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.raven.springbootmanytomany.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.*;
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

    public List<Feature> askSuggestion(String text) {

        return Arrays.asList(
                Feature.builder()
                        .id("1")
                        .title("Advanced React Patterns")
                        .type("course")
                        .provider("Frontend Masters")
                        .difficulty("Advanced")
                        .duration("6 giờ")
                        .rating(4.8)
                        .reason("Dựa trên task \"Xây dựng hệ thống xác thực\", bạn sẽ cần hiểu sâu về React patterns")
                        .skills(Arrays.asList("React","\"React\""))
                        .url("#")
                        .thumbnail("https://images.pexels.com/photos/11035380/pexels-photo-11035380.jpeg?w=200")
                        .build(),
                Feature.builder()
                        .id("1")
                        .title("Advanced React Patterns")
                        .type("course")
                        .provider("Frontend Masters")
                        .difficulty("Advanced")
                        .duration("6 giờ")
                        .rating(4.8)
                        .reason("Dựa trên task \"Xây dựng hệ thống xác thực\", bạn sẽ cần hiểu sâu về React patterns")
                        .skills(Arrays.asList("React","\"React\""))

                        .url("#")
                        .thumbnail("https://images.pexels.com/photos/11035380/pexels-photo-11035380.jpeg?w=200")
                        .build(),
                Feature.builder()
                        .id("1")
                        .title("Advanced React Patterns")
                        .type("course")
                        .provider("Frontend Masters")
                        .difficulty("Advanced")
                        .duration("6 giờ")
                        .rating(4.8)
                        .reason("Dựa trên task \"Xây dựng hệ thống xác thực\", bạn sẽ cần hiểu sâu về React patterns")
                        .skills(Arrays.asList("React","\"React\""))
                        .url("#")
                        .thumbnail("https://images.pexels.com/photos/11035380/pexels-photo-11035380.jpeg?w=200")
                        .build()
        );

    }


    public List<Suggestion> askCourseSuggestion(String text) {
        System.out.println("begin asking");
        text += "Để phục vụ cho task " + text +  " tôi cần những kiến thức gì";
        text += "Hãy trả về JSON array thật nhanh chỉ cần 3 kết quả, \n" +
                "    mỗi phần tử gồm:\n" +
                "    - id:string là số bất kỳ không trùng lặp\n" +
                "    - title: string là tên kiến thức tôi cần tìm hiểu\n" +
                "    - type: string Mặc định là course\n" +
                "    - provider: string Mặc định là provider\n" +
                "    - difficulty: string là mức độ từ beginner tới advance\n" +
                "    - duration: string Thời gian trung bình để tìm hiểu\n" +
                "    - rating: string random điểm từ 4 tới 5\n" +
                "    - reason: Giới thiệu qua\n" +
                "    - skills: kiến thức học hỏi  \n" +
                "    - url: string Link tham khảo \n" +
                "    - thumbnail: là link url ảnh \n" +
                "    Không giải thích gì thêm, chỉ trả về JSON thuần. ví dụ " + "{\n" +
                "            \"id\": \"1\",\n" +
                "                \"title\": \"Advanced React Patterns\",\n" +
                "                \"type\": \"course\",\n" +
                "                \"provider\": \"Frontend Masters\",\n" +
                "                \"difficulty\": \"Advanced\",\n" +
                "                \"duration\": \"6 giờ\",\n" +
                "                \"rating\": 4.8,\n" +
                "                \"reason\": \"Dựa trên task \\\"Xây dựng hệ thống xác thực\\\", bạn sẽ cần hiểu sâu về React patterns\",\n" +
                "                \"skills\": \"React\",\n" +
                "                \"url\": \"#\",\n" +
                "                \"thumbnail\": \"https://images.pexels.com/photos/11035380/pexels-photo-11035380.jpeg?w=200\"\n" +
                "        }";

        System.out.println("Question :" +  text);

        text = askChatGpt(text);

        System.out.println(text);

        return extractAndParse(text);
    }

    public List<UiTask> askUiTaskSuggestion(TaskRequest request) {
        System.out.println("begin asking askUiTaskSuggestion");
        String question = "";

        question += "Sắp xếp lại cho tôi theo mức độ ưu tiên công việc dựa vào data tôi truyền vào" + request;
        question += "Hãy trả về JSON array \n" +
                "    Không giải thích gì thêm, chỉ trả về JSON thuần có cấu trúc như sau  "
                + "{\n" +
                "          id: " +
                "          type: " +
                "          title:" +
                "          description" +
                "          impact: " +
                "          reasoning: " +
                "          action:" +
                "        }";

        System.out.println(question);

        question = askChatGpt(question);

        System.out.println(question);

        return extractAndParseUiTask(question);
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

    public static List<UiTask> extractAndParseUiTask(String rawText) {
        try {
            // Tìm vị trí bắt đầu và kết thúc của JSON array
            int start = rawText.indexOf("[");
            int end = rawText.lastIndexOf("]") + 1;

            if (start == -1 || end == -1) {
                throw new RuntimeException("Không tìm thấy JSON array trong chuỗi");
            }

            String json = rawText.substring(start, end);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, new TypeReference<List<UiTask>>() {});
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

}
