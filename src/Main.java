import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        ArrayList<String> strings2 = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            String a1 = input.next();
            strings.addLast(a1);
            String a2 = input.next();
            strings2.addLast(a2);
        }
        ArrayList<String> strings3 = new ArrayList<>(strings);
        strings3.retainAll(strings2);
        System.out.println(strings3);


    }
}