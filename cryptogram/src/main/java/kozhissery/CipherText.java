package kozhissery;

import java.util.ArrayList;
import java.util.Random;

class CipherText {
    private String text;
    private String cipheredText;
    private ArrayList<Character> replacements;
    private ArrayList<Character> alphabet;
    private Random rand;
    private String key;
    private int start;

    public CipherText() {
        this.text = "Test test test";
        this.rand = new Random();
        this.alphabet = new ArrayList<>(26);
        this.replacements = new ArrayList<>(26);
        this.key = "hi";

        for (int i = 65; i <= 90; i++) {
            this.alphabet.add((char) i);
        }
    }

    public CipherText(String text, String key) {
        this.text = text;
        this.rand = new Random();
        this.alphabet = new ArrayList<>(26);
        this.replacements = new ArrayList<>(26);
        this.key = key;

        for (int i = 65; i <= 90; i++) {
            this.alphabet.add((char) i);
        }
    }

    public ArrayList<Character> getReplacement() {
        return this.replacements;
    }

    public ArrayList<Character> getAlphabet() {
        return this.alphabet;
    }

    public String getCipheredText() {
        return this.cipheredText;
    }

    public String getQuote() {
        return this.text;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setText(String text) {
        this.text = text;
    }

    private ArrayList<Character> unorderReplacements() {
        ArrayList<Character> keySeperated = new ArrayList<>();
        for (int j = 0; j < this.key.length(); j++) {
            if (!keySeperated.contains(Character.toUpperCase(this.key.charAt(j)))) {
                keySeperated.add(Character.toUpperCase(this.key.charAt(j)));
            }
        }

        ArrayList<Character> unorderedChars = new ArrayList<>();
        unorderedChars.addAll(keySeperated);

        for (int i = 0; i < 26; i++) {
            if (!unorderedChars.contains(this.alphabet.get(i))) {
                unorderedChars.add(this.alphabet.get(i));
            }
        }

        return unorderedChars;
    }

    public void makeKey() {
        this.start = this.rand.nextInt(1, 26);
        ArrayList<Character> unorderedChars = unorderReplacements();

        ArrayList<Character> orderedChars = new ArrayList<>(unorderedChars);
        for (int k = 0; k <= 25; k++) {
            orderedChars.set((k + this.start) % 26, unorderedChars.get(k));
        }

        this.replacements = orderedChars;
    }

    public void aristocratK2() {
        char[] cipherTextChars = new char[this.text.length()];
        for (int i = 0; i < this.text.length(); i++) {
            if (this.alphabet.contains(Character.toUpperCase(this.text.charAt(i)))) {
                int indexInAlphabet = this.alphabet.indexOf(Character.toUpperCase(this.text.charAt(i)));
                cipherTextChars[i] = this.replacements.get(indexInAlphabet);
            } else {
                cipherTextChars[i] = this.text.charAt(i);
            }
        }
        this.cipheredText = new String(cipherTextChars);
    }

    public void aristocratK1() {
        char[] cipherTextChars = new char[this.text.length()];
        for (int i = 0; i < this.text.length(); i++) {
            if (this.alphabet.contains(Character.toUpperCase(this.text.charAt(i)))) {
                int indexInReplacements = this.replacements.indexOf(Character.toUpperCase(this.text.charAt(i)));
                cipherTextChars[i] = this.alphabet.get(indexInReplacements);
            } else {
                cipherTextChars[i] = this.text.charAt(i);
            }
        }
        this.cipheredText = new String(cipherTextChars);
    }

    public void aristocratK3() {
        // the higher the offset the harder it is (unless its an aristocrat ig and u js
        // solve it by brute forcing it, ignoring the k type) so i limited it to 15
        int offset = this.rand.nextInt(1, 15);
        ArrayList<Character> unorderedReplacements = unorderReplacements();
        ArrayList<Character> offsetChars = new ArrayList<>(unorderedReplacements);

        for (int k = 0; k <= 25; k++) {
            offsetChars.set((k + offset) % 26, unorderedReplacements.get(k));
        }

        char[] cipherTextChars = new char[this.text.length()];
        for (int i = 0; i < this.text.length(); i++) {
            if (unorderedReplacements.contains(Character.toUpperCase(this.text.charAt(i)))) {
                int indexInOffset = offsetChars.indexOf(Character.toUpperCase(this.text.charAt(i)));
                cipherTextChars[i] = unorderedReplacements.get(indexInOffset);
            } else {
                cipherTextChars[i] = this.text.charAt(i);
            }
        }
        this.cipheredText = new String(cipherTextChars);
    }

    public void patristocratK1() {
        aristocratK1();

        ArrayList<Character> cipherTextChars = new ArrayList<>();
        for (int i = 0; i < this.cipheredText.length(); i++) {
            if (this.alphabet.contains(this.cipheredText.charAt(i))) {
                cipherTextChars.add(this.cipheredText.charAt(i));
            }
        }

        for (int j = 5; j < cipherTextChars.size(); j += 5) {
            cipherTextChars.add(j, ' ');
        }

        StringBuilder newCipherText = new StringBuilder();

        for (char c : cipherTextChars) {
            newCipherText.append(c);
        }

        this.cipheredText = newCipherText.toString();
    }

    public void patristocratK2() {
        aristocratK2();

        ArrayList<Character> cipherTextChars = new ArrayList<>();
        for (int i = 0; i < this.cipheredText.length(); i++) {
            if (this.alphabet.contains(this.cipheredText.charAt(i))) {
                cipherTextChars.add(this.cipheredText.charAt(i));
            }
        }

        for (int j = 5; j < cipherTextChars.size(); j += 5) {
            cipherTextChars.add(j, ' ');
        }

        StringBuilder newCipherText = new StringBuilder();

        for (char c : cipherTextChars) {
            newCipherText.append(c);
        }

        this.cipheredText = newCipherText.toString();
    }

    public void patristocratK3() {
        aristocratK3();

        ArrayList<Character> cipherTextChars = new ArrayList<>();
        for (int i = 0; i < this.cipheredText.length(); i++) {
            if (this.alphabet.contains(this.cipheredText.charAt(i))) {
                cipherTextChars.add(this.cipheredText.charAt(i));
            }
        }

        for (int j = 5; j < cipherTextChars.size(); j += 5) {
            cipherTextChars.add(j, ' ');
        }

        StringBuilder newCipherText = new StringBuilder();

        for (char c : cipherTextChars) {
            newCipherText.append(c);
        }

        this.cipheredText = newCipherText.toString();
    }
}
