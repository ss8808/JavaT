package Week1.Day5.Exercise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class StudentMarks {

    public static void addStudentMarks(HashMap<String, Integer> map,String name,int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid Marks for  "+ name+ ":"+marks+"must be between 0 and 100");
        }
        map.put(name,marks);
    }

    public static void main(String[] args) {
        HashMap<String, Integer> studentMarks = new HashMap<>();
        ArrayList<String> topScorers = new ArrayList<>();

        try{
            addStudentMarks(studentMarks,"Raj",10);
            addStudentMarks(studentMarks,"Srina",25);
            addStudentMarks(studentMarks,"Shirish",78);
            addStudentMarks(studentMarks,"Sara",90);

            addStudentMarks(studentMarks,"Sara",105);

            for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
                if (entry.getValue()>80) {
                    topScorers.add(entry.getKey());
                }
            }

            System.out.println("Student Marks:");
            for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
                System.out.println(entry.getKey()+": "+entry.getValue());
            }

            System.out.println("Top Scorers:");
            for (String topScorer : topScorers) {
                System.out.println(topScorer);
            }
        } catch (InvalidMarksException e) {
            System.out.println("Error: "+e.getMessage());
        } finally {
            System.out.println("\n Complete");
        }
    }
}
