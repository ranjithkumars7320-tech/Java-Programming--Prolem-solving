
import java.util.Scanner;

public class wipro1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];
        int pairs = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (a[i] != -1) {
                for (int j = i + 1; j < n; j++) {
                    if (a[i] == a[j]) {
                        pairs++;
                        a[i] = -1;
                        a[j] = -1;
                        break;
                    }
                }
            }
        }

        System.out.println(pairs);
    }
}
