package Week1.Day2;

public class StringExer {
    public static void main(String[] args) {
        String text = "Java Training For Interns";

        System.out.println("Trimmed text: "+ text.trim());
        System.out.println("Length of text: "+ text.length());
        System.out.println("Index of Training: "+ text.indexOf("Training"));
        System.out.println("Contains Interns?: "+ text.contains("Interns"));
        System.out.println("Substring: "+ text.substring(0,3));
        System.out.println("Replace: "+ text.replace("Java","Python"));


        String[] words = text.trim().split("\\s+");
        for (String word : words) {
            System.out.println(word);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);
            if (i < words.length - 1) {
                sb.append("-");
            }
        }

        System.out.println(sb.toString());
    }

}
