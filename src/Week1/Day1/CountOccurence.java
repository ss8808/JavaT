package Week1.Day1;

public class CountOccurence {
    public static void main(String[] args) {
        String word = "Mississippi";
        int count = 0;

        for (int i =0;i<word.length();i++){
            if (word.charAt(i)=='i'){
                count++;
            }
        }
        System.out.println("The number of i occurence:"+ count);
    }
}
