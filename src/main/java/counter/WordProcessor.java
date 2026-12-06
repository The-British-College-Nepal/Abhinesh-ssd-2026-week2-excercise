package counter;

/**
 * WordProcessor implementation of the {@link Counter} interface.
 *
 * @author Abhinesh
 */
public class WordProcessor implements Counter {

    private String text = "";

    /**
     * Gets the fallback text.
     *
     * @return the fallback text
     */
    public String getText() {
        return text;
    }

    /**
     * Sets the fallback text used when a null sentence is passed.
     *
     * @param text the fallback text
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Counts the number of words in the given sentence.
     * If sentence is null, the fallback text is used.
     *
     * @param sentence input string to analyze
     * @return number of words
     */
    @Override
    public int countWords(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        if (sentence.isEmpty()) {
            return 0;
        }
        return sentence.split(" ").length;
    }

    /**
     * Counts alphabetic letters only, ignoring spaces, punctuation, and digits.
     * If sentence is null, the fallback text is used.
     *
     * @param sentence input string to analyze
     * @return count of alphabetic letters
     */
    @Override
    public int countLetters(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        int letters = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (Character.isLetter(sentence.charAt(i))) {
                letters++;
            }
        }
        return letters;
    }

    /**
     * Returns the total character length of the sentence (including spaces).
     * If sentence is null, the fallback text is used.
     *
     * @param sentence input string to analyze
     * @return total length
     */
    @Override
    public int getLength(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        return sentence.length();
    }
}