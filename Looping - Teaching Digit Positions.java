import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String n = sc.next();      
        int k = sc.nextInt();     
        int le = n.length();

        boolean found = false;

        for (int i = 0; i < le ; i++) {
            if (i == k - 1) {
                System.out.println(n.charAt(i));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        sc.close();
    }
}
