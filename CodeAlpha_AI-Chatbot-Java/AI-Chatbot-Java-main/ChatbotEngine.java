import java.util.*;

public class ChatbotEngine {

    private Map<String, List<String>> knowledgeBase;
    private Random random;

    public ChatbotEngine() {

        random = new Random();

        knowledgeBase = new HashMap<>();

        knowledgeBase.put("greeting", Arrays.asList(
                "Hello! ",
                "Hi there!",
                "Hey! How can I help?",
                "Greetings!"
        ));

        knowledgeBase.put("ai", Arrays.asList(
                "AI stands for Artificial Intelligence.",
                "Artificial Intelligence simulates human thinking.",
                "AI helps machines learn from data."
        ));

        knowledgeBase.put("java", Arrays.asList(
                "Java was created by James Gosling.",
                "Java is platform independent.",
                "Java is widely used in software development."
        ));

        knowledgeBase.put("bye", Arrays.asList(
                "Goodbye ",
                "See you later!",
                "Have a nice day!"
        ));
    }

    public String getResponse(String input) {

        input = input.toLowerCase();

        if(containsAny(input,"hello","hi","hey"))
            return randomResponse("greeting");

        if(containsAny(input,"ai","artificial intelligence"))
            return randomResponse("ai");

        if(containsAny(input,"java"))
            return randomResponse("java");

        if(containsAny(input,"bye","exit"))
            return randomResponse("bye");

        return "Interesting question 🤔 please ask differently.";
    }

    private boolean containsAny(String input, String... words) {

        for(String word : words)

            if(input.contains(word))

                return true;

        return false;
    }

    private String randomResponse(String key) {

        List<String> responses = knowledgeBase.get(key);

        return responses.get(random.nextInt(responses.size()));
    }
}