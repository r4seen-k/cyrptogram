package kozhissery;

public class Main {
    public static void main(String[] args) {
        String quote = Quote.whoIsJason();
        CipherText cipher = new CipherText(quote, "bitterbutters");
        cipher.makeKey();
        cipher.aristocratK1();
        System.out.println(cipher.getCipheredText());
        cipher.aristocratK2();
        System.out.println(cipher.getCipheredText());
        cipher.aristocratK3();
        System.out.println(cipher.getCipheredText());
        System.out.println(quote);
    }
}