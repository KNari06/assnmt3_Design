public class Main {
    public static void main(String[] args) {
        RussianSpeaker student = new RussianSpeaker();
        Dictionary dict = new Dictionary();
        EnglishSpeaker translator = new TranslatorAdapter(student, dict);

        String[] phrases = {"Hello", "How are you?", "Good morning", "I like programming"};

        for (String phrase : phrases) {
            translator.speakEnglish(phrase);
        }
    }
}
