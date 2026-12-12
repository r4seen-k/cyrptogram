package kozhissery;

import java.util.ArrayList;
import java.util.Random;

class CipherText {
    private String text;
    private ArrayList<Character> replacements;
    private ArrayList<Character> alphabet;
    private Random rand;
    private String key;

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
            alphabet.add((char) i);
        }
    }

    public ArrayList<Character> getReplacement() {
        return this.replacements;
    }

    public void makeKeyK1() {
        int start = this.rand.nextInt(26);

        ArrayList<Character> keySeperated = new ArrayList<>();
        for (int j = 0; j < this.key.length(); j++) {
            if (!keySeperated.contains(Character.toUpperCase(this.key.charAt(j)))) {
                keySeperated.add(Character.toUpperCase(this.key.charAt(j)));
            }
        }
        System.out.println(start);

        ArrayList<Character> unorderedChars = new ArrayList<>();
        unorderedChars.addAll(keySeperated);

        for (int i = 0; i < 26; i++) {
            if (!unorderedChars.contains(this.alphabet.get(i))) {
                unorderedChars.add(this.alphabet.get(i));
            }
        }

        ArrayList<Character> unorderedChars2 = new ArrayList<>(unorderedChars);
        for (int k = 0; k <= 25; k++) {
            unorderedChars2.set((k + start) % 26, unorderedChars.get(k));
        }

        this.replacements = unorderedChars2;
    }
}
