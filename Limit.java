import java.util.Scanner;
import java.util.Arrays;
public class Limit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val[] = {10, 101, 472, 362, 84, 472, 93, 9};
        System.out.println(Arrays.toString(val));
        int limit = sc.nextInt();
        for (int i = 0; i < val.length; i++) {
            if (val[i] > limit) {
                val[i] = limit;
            }
        }
        System.out.println(Arrays.toString(val));
    }
}
