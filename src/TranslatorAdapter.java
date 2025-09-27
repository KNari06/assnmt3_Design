public class TranslatorAdapter implements EnglishSpeaker {
    private RussianSpeaker student;
    private Dictionary dict;

    public TranslatorAdapter(RussianSpeaker student, Dictionary dict) {
        this.student = student;
        this.dict = dict;
    }

    @Override
    public void speakEnglish(String words) {
        System.out.println("Учитель сказал: " + words);
        String russian = dict.translate(words);
        student.understand(russian);
    }
}
