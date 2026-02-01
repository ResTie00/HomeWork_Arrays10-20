import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> integers = new ArrayList<Integer>();
        List<Integer>odds = new ArrayList<>();
        List<Integer>evens = new ArrayList<>();
        int size = sc.nextInt();
        for (int i = 0; i < size; i++) {
            integers.add(sc.nextInt());
        }
        for (Integer integer : integers) {
            if (integer % 2 == 0) {
                evens.add(integer);
            }
            else {
                odds.add(integer);
            }
        }
        System.out.println(integers);
        System.out.println(evens);
        System.out.println(odds);
    }
}
