import java.util.Arrays;
public class Doubled {
    public static void main(String[] args) {
        int val[] = {5, 72, 20, 374, 64, 1};
        int val2[] = new int[val.length];
        for (int i = 0; i < val.length; i++) {
            val2[i] = (2 * val[i]);
        }
        System.out.println(Arrays.toString(val));
        System.out.println(Arrays.toString(val2));
    }
}
