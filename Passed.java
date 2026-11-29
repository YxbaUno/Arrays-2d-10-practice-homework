import java.util.Scanner;
public class Passed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val[] = new int[6];
        int count = 0;
        for (int i = 0; i < val.length; i++) {
            System.out.println("Enter your score: [" + (i + 1)+ "] (0-100)");
            val[i] = sc.nextInt();
        }
        for (int i = 0; i < val.length; i++) {
            if (val[i] >= 60) {
                count++;
            }
        }
        System.out.println("Passed: " + count);
    }
}
