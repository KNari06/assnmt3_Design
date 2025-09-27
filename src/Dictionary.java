import java.util.HashMap;
import java.util.Map;

public class Dictionary {
    private Map<String, String> words = new HashMap<>();

    public Dictionary() {
        words.put("hello", "Привет");
        words.put("how are you?", "Как дела?");
        words.put("good morning", "Доброе утро");
    }

    public String translate(String english) {
        String result = words.get(english.toLowerCase());
        if (result == null) {
            return "Перевод неизвестен: " + english;
        }
        return result;
    }
}
