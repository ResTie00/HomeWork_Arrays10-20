import java.util.ArrayList;
import java.util.Scanner;

public class Main19 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        ArrayList<Integer> len = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int size = input.nextInt();
        for (int i = 0; i < size; i++) {
            fruits.add(input.next());
        }
        for (String fruit : fruits) {
            len.add(fruit.length());
        }
        System.out.println(fruits);
        System.out.println(len);
    }
}
