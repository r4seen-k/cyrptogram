package kozhissery;

public class Main {
    public static void main(String[] args) {
        CipherText cipher = new CipherText("Scioly is kinda goated", "bitterbutters");
        cipher.makeKeyK1();
        System.out.println(cipher.getReplacement().toString());
    }
}