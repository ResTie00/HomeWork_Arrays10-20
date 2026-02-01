import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        int size = sc.nextInt();
        for (int i = 0; i < size; i++) {
            departments.add(new ArrayList<>(List.of(sc.next(), sc.next())));
        }
        System.out.println(departments);
    }
}
