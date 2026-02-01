import java.util.ArrayList;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int ArSize = scanner.nextInt();
        for (int i = 0; i < ArSize; i++) {
            strings.add(scanner.next());
        }
        strings.removeIf(string -> string.length()%2==0);
        System.out.println(strings);
    }
}
