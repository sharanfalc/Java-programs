import java.util.Scanner;

public class PyramidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int totalCols = 2 * n - 1;
        int mid = n - 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < totalCols; j++) {
                if (Math.abs(j - mid) <= i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
