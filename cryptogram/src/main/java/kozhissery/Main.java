package kozhissery;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean gameLoop = true;

        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Getting quote...");
        String quote = Quote.whoIsJason();
        System.out.println("Quote found");

        CipherText cipherText = new CipherText(quote, "default");
        cipherText.makeKey();
        String[] possibleKeys = new String[] { "hackclub", "codebusters", "sixseven", "laptop" };
        String action;
        while (gameLoop) {
            System.out.println(
                    "\n\nList of commands\nnew quote: get a new quote\nk1 aristocrat: cipher text using k1 cipher");
            System.out.println(
                    "k2 aristocrat: cipher text using k2 cipher\nk3 aristocrat: cipher text using k3 cipher");
            System.out.println("k1 patristocrat: cipher text using k1 cipher but display as a patristocrat");
            System.out.println("k2 patristocrat: cipher text using k2 cipher but display as a patristocrat");
            System.out.println("k3 patristocrat: cipher text using k3 cipher but display as a patristocrat");
            System.out.println("show answer: reveal the deciphered text\nexit: exit the program\n\nenter command: ");

            action = scanner.nextLine().trim();
            switch (action.toLowerCase()) {
                case ("new quote") -> {
                    quote = Quote.whoIsJason();
                    cipherText.setText(quote);
                    System.out.println("new quote found");
                }
                case ("k1 aristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.aristocratK1();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("k2 aristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.aristocratK2();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("k3 aristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.aristocratK3();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("k1 patristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.patristocratK1();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("k2 patristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.patristocratK2();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("k3 patristocrat") -> {
                    String key = possibleKeys[rand.nextInt(4)];
                    cipherText.setKey(key);
                    cipherText.makeKey();
                    cipherText.patristocratK3();
                    System.out.println("\n\n" + cipherText.getCipheredText());
                }
                case ("show answer") -> {
                    System.out.println("\n\n" + cipherText.getQuote());
                }
                case ("exit") -> {
                    gameLoop = false;
                }
                default -> System.out.println("\n\nDidnt recognize that command");
            }
        }
        scanner.close();
    }

}