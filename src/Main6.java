import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        ArrayList<String> dayOfTheWeek = new ArrayList<String>();
        dayOfTheWeek.add("Monday");
        dayOfTheWeek.add("Tuesday");
        dayOfTheWeek.add("Wednesday");
        dayOfTheWeek.add("Thursday");
        dayOfTheWeek.add("Friday");
        dayOfTheWeek.add("Saturday");
        dayOfTheWeek.add("Sunday");
        System.out.println(dayOfTheWeek);
        Collections.rotate(dayOfTheWeek, -2);
        System.out.println(dayOfTheWeek);
    }
}
