import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        int n = S.nextInt(); 
        int r = S.nextInt();  

        Integer[] ar = new Integer[n];  

      
        for (int i = 0; i < n; i++) {
            ar[i] = S.nextInt();
        }

        Arrays.sort(ar, Collections.reverseOrder());


        int sum = 0;
        for (int i = 0; i < r; i++) {
            sum += ar[i];
        }

        System.out.print(sum);
    }
}
