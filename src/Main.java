public class Main {
    public static void main(String[] args) {

        //7TASK----------------------------------------
        String word = "EDUCATION";
        int count = 0;
        String vowels = "aeiou";
        String lowerWord = word.toLowerCase();

        for(int i = 0; i < lowerWord.length(); i++){
            char c = lowerWord.charAt(i);
            if(vowels.indexOf(c) != -1){
                count++;
            }
        }
        System.out.println("Vowels in a word " + word + ": " + count);

        //8TASK----------------------------------------
        String text = "room 2011";
        int count1 = 0;
        String numbers = "1234567890";


        for(int i = 0; i < text.length(); i++){
            char c1 = text.charAt(i);
            if(numbers.indexOf(c1) != -1){
                count1++;
            }
        }
        System.out.println("Digits in the text " + text + ": " + count1 );

        //9TASK-------------------------------
        String word1 = "programming";
        String reversed = "";
        for(int i = word1.length() - 1; i >= 0; i--){
            reversed += word1.charAt(i);
        }
        System.out.println("The word " + word1 + " reversed: " + reversed);

        //10TASK
        String word2 = "AzizA";
        String reversed2 = "";
        for(int i = word2.length() - 1; i >= 0; i--){
            reversed2 += word2.charAt(i);
        }
        System.out.println(word2 + " is palindrome: " + word2.equalsIgnoreCase(reversed2));

        //11TASK
        String text1 = "I  want   to sleep";
        int count2 = 0;

        for(int i = 0; i < text1.length(); i++){
            char c = text1.charAt(i);
            if(c != ' '){
                if( i == 0 || text1.charAt(i -1) == ' '){
                    count2++;
                }
            }
        }
        System.out.println("Words in this text: " + count2);


        //12TASk
        String wword = "banana";
        char n = wword.charAt(0);
        int maxCount = 0;

        for(int i = 0; i < wword.length(); i++){
            char current = wword.charAt(i);
            int count3 = 0;

            for(int j = 0; j < wword.length(); j++){
                if(wword.charAt(j) == current){
                    count3++;
                }
            }
            if(count3 > maxCount){
                maxCount = count3;
                n = current;
            }
        }
        System.out.println("The most common character in a word '" + wword + "' is '" + n + "'");

    }
}
