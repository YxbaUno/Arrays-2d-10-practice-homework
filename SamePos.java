public class SamePos {
    public static void main(String[] args) {
        int val[] = {5, 72, 20, 374, 64, 1};
        int val2[] = {76, 28, 20, 811, 6, 101};
        int count = 0;
        for (int i = 0; i < val.length; i++) {
            if (val[i] == val2[i]) {
                count++;
            }
        }
        System.out.println("Matches: " + count);
    }
}
