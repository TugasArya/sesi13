import java.util.Arrays;

public class aktivitas1 {
    public static void main(String[] args) {
        int[] data = {34, 7, 23, 32, 5, 62};

        System.out.println("Array sebelum sorting: " + Arrays.toString(data));

        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
        System.out.println("Array setelah sorting: " + Arrays.toString(data));
    }
}
