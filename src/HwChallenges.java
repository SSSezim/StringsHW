import java.util.Scanner;
public class HwChallenges {
    void main() {
        Scanner sc = new Scanner(System.in);

        //A) Password rules------------------------
        System.out.print("Enter your password: ");
        String password = sc.nextLine();
        boolean upperCase = false;
        boolean lowerCase = false;
        boolean digit = false;

        for(int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(Character.isUpperCase(c)){
                upperCase = true;
            }
            if(Character.isLowerCase(c)){
                lowerCase = true;
            }
            if(Character.isDigit(c)){
                digit = true;
            }
        }
        if(password.length() >= 8 && upperCase && lowerCase && digit){
            System.out.println("Pass✅");
        } else {
            System.out.println("Fail❌");
        }

        //B) Simple encoder------------------
        System.out.print("Enter your word: ");
        String word = sc.nextLine();
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String result = "";

        for(int i = 0; i < word.length(); i++){
            char m = word.charAt(i);
            if(Character.isUpperCase(m)){
                if(m == 'Z' ){
                    result += 'A';
                } else {
                    result += alphabet.charAt(alphabet.indexOf(m) + 1);
                }
            } else {
                result += m;
            }
        }
        System.out.println(word + " -> " + result);

        //C) Character Frequency------------------
        System.out.print("Enter your word: ");
        String word1 = sc.nextLine();

        for(int i = 0; i < word1.length(); i++) {
            char c = word1.charAt(i);
            int count = 0;

            if (word1.indexOf(c) == i) {
                for (int j = 0; j < word1.length(); j++) {
                    if (word1.charAt(j) == c) {
                        count++;
                    }
                }
                System.out.println(c + ": " + count);
            }
        }
        sc.close();
    }
}
