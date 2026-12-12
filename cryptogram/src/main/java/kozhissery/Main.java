package kozhissery;

public class Main {
    public static void main(String[] args) {
        String quote = Quote.whoIsJason();
        CipherText cipher = new CipherText(quote, "bitterbutters");
        cipher.makeKeyK1();
        cipher.cipherTheText();
        System.out.println(cipher.getAlphabet().toString());
        System.out.println(cipher.getReplacement().toString());
        System.out.println(cipher.getCipheredText());
        System.out.println(quote);
    }
}