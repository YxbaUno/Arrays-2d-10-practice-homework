public class HighestOfRow {
    public static void main(String[] args) {
        int val[][] = {
            {5, 72, 20, 45},
            {87, 5, 10, -78},
            {34, 929, 3, 1076}
        };
        for (int i = 0; i < val.length; i++) {
            int highest = val[i][0];
            for (int j = 0; j < val[i].length; j++) {
                if (highest < val[i][j]) {
                    highest = val[i][j];
                }
            }
            System.out.println("Highest number in " + (i + 1) + " row is " + highest);
        }
    }
}
