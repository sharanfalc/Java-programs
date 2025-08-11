 import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        int x = scanner.nextInt();
        int u = scanner.nextInt();
        int result = x * u;

        int hour12 = result % 12;
        if(hour12==0)
            {
            hour12=12;
            }
        System.out.println(hour12);
    }
}
