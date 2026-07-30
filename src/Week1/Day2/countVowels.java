package Week1.Day2;

public class countVowels {
    public static void main(String[] args) {

        String text = "Problematic World";

        int result = countVowel(text);
        System.out.println(result);

    }
    public static int countVowel(String s){
        int count = 0;
        String word = s.toLowerCase();
        for (int i =0;i<s.length();i++){
            char ch = word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'){
                count++;
            }
        }
        return count;
    }
}
