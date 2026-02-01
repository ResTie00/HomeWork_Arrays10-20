import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> movieNames = new ArrayList<>();
        int size = sc.nextInt();
        for (int i = 0; i < size; i++) {
            movieNames.add(sc.next());
        }
        System.out.println(movieNames);
        String s = Collections.max(movieNames);
        movieNames.removeIf(s1 ->  s1.equals(s));
        String max = Collections.max(movieNames);
        System.out.println(max);
    }
}
