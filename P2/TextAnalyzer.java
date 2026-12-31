import java.util.Scanner;

public class TextAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().trim();

        String[] words = text.split("\\s+");

        int length = text.length();
        int wordCount = words.length;

        String initials = "";
        String longest = words[0];

        for (String word : words) {
            initials = initials + Character.toUpperCase(word.charAt(0));

            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Length: " + length);
        System.out.println("Words: " + wordCount);
        System.out.println("Initials: " + initials);
        System.out.println("Longest: " + longest);

        sc.close();
    }
}
