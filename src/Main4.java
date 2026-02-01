import java.util.ArrayList;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> strings = new ArrayList<String>();
        for (int i = 0; i < n; i++) {
            strings.add(sc.next());
        }
        System.out.println(strings);

        for (int i = 0; i < strings.size(); i++) {
            StringBuilder builder = new StringBuilder(strings.get(i));
            for (int j = 0; j < builder.length(); j++) {
                char ch = builder.charAt(j);
                if (ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o' || ch == 'u') {
                    builder.setCharAt(j, '*');
                }
            }
            strings.set(i,builder.toString());
        }
        System.out.println(strings);
    }
}
