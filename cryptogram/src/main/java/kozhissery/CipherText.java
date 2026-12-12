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
        for (int j = 0; j < 26; j++) {
            this.replacements.add('.');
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
        for (int j = 0; j < 26; j++) {
            this.replacements.add('.');
        }
    }

    public ArrayList<Character> getReplacement() {
        return this.replacements;
    }

    public void makeKeyK1() {
        int start = 25;

        ArrayList<Character> keySeperated = new ArrayList<>();
        for (int j = 0; j < this.key.length(); j++) {
            if (!keySeperated.contains(Character.toUpperCase(this.key.charAt(j)))) {
                keySeperated.add(Character.toUpperCase(this.key.charAt(j)));
            }
        }
        System.out.println(start);

        for (int k = 1; k <= keySeperated.size(); k++) {
            if (start + k <= 26) {
                this.replacements.set(k + start - 1, keySeperated.get(k - 1));
            } else {
                this.replacements.set(Math.floorMod(k + start - 1, 26), keySeperated.get(k - 1));
            }
        }

        for (int i = 65; i < 65 + start; i++) {
            if (!this.replacements.contains((char) i)) {
                int index = i - 65;
                while (!(this.replacements.get(index) == '.')) {
                    index += 1;
                }
                this.replacements.set(index, (char) i);
            }
        }

        this.replacements.removeIf(item -> item.equals('.'));

        for (int i = 0; i < 26; i++) {

            char letter = this.alphabet.get((start + i) % 26);
            if (!this.replacements.contains(letter)) {
                this.replacements.add(letter);
            }
        }
    }
}
