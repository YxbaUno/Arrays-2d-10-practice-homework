public class SumOfRow {
    public static void main(String[] args) {
        int val[][] = {
            {5, 72, 20},
            {87, 5, 10},
            {34, 929, 3}
        };
        for (int i = 0; i < val.length; i++) {
            int sum = 0;
            for (int j = 0; j < val[i].length; j++) {
                sum += val[i][j];
            }
            System.out.println("Sum of " + (i + 1) + " row is " + sum);
        }
    }
}
