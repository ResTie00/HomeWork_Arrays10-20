import java.util.ArrayList;

public class Main7 {
    public static void main(String[] args) {
        ArrayList<String> nameStudents = new ArrayList<>();
        nameStudents.add("Sam");
        nameStudents.add("Sam1");
        nameStudents.add("Sam2");
        nameStudents.add("");
        nameStudents.add("Sam3");
        nameStudents.add("");
        nameStudents.removeIf(String::isEmpty);
        System.out.println(nameStudents);
    }
}
