import java.util.Scanner;
public class FirstMatching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int val[] = {10, 101, 472, 362, 84, 472, 93, 9};
        int number = sc.nextInt();
        int found = 0;
        for (int i = 0; i < val.length; i++) {
            if (val[i] == number) {
                System.out.println("Found at index: " + i);
                found++;
                break;
            }
        }
        if (found == 0) {
            System.out.println("Not Found");
        }
    }
}
