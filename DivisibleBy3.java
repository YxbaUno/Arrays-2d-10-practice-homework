import java.util.Scanner;
public class DivisibleBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val[] = new int[10];
        int count = 0;
        for (int i = 0; i < val.length; i++) {
            System.out.println("Enter number for [" + i + "]");
            val[i] = sc.nextInt();
        }
        for (int i = 0; i < val.length; i++) {
            if (val[i] % 3 == 0) {
                count++;
            }
        }
        System.out.println("Numbers divisible by 3: " + count);
    }
}
