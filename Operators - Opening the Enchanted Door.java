import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();

        int last= num % 10;
        int first= num;
        while (first >= 10) {
            first /= 10;
        }

        System.out.println(first+last);
    }
}

