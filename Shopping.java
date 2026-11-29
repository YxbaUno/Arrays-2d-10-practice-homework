import java.util.Scanner;
public class Shopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val[] = new int[5];
        int sum = 0;
        double average = 0;
        for (int i = 0; i < val.length; i++) {
            System.out.println("Enter price of " + (i + 1) + " item");
            val[i] = sc.nextInt();
            sum += val[i];
        }
        average = (double) sum / val.length;
        System.out.println("Sum is: " + sum);
        System.out.println("Average is: " + average);
    }
}
