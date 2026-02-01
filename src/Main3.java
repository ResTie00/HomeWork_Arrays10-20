import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            strings.add(scanner.next());
        }
        System.out.println(strings);

        Collections.sort(strings);
        System.out.println(strings);
        System.out.println(strings.getFirst());

    }
}
