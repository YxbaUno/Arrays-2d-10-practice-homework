public class SumOdd {
    public static void main(String[] args) {
        int val[] = {15, 17, 231, 0, 73, 16, 102, 22};
        int sum = 0;
        for (int i = 0; i < val.length; i++) {
            if (i % 2 != 0) {
                sum += val[i];
            }
        }
        System.out.println("Sum of odd indices: " + sum);
    }
}
