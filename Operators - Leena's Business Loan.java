import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        float d = s.nextFloat();  
        float f = s.nextFloat();  
        float g = s.nextFloat();  

        float in = (d * f * g) / 100;
        float tot = d + in;
        float k = (0.2f * in)/10;  
        float h = tot - k;

        
        System.out.printf("Interest: %.2f\n", in);
        System.out.printf("Total Amount: %.2f\n", tot);
        System.out.printf("Discount: %.2f\n",k);
        System.out.printf("Final Settlement Amount: %.2f\n", h);
    }
}
