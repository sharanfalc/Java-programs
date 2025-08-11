import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c;
        if((a<0) || (b<0))
        {
            System.out.println("Invalid Input");
        }
        
        else if (b>a){
           c = b-a;
            
            int d =(c*100)/a;
            System.out.println("Profit - " +d+ "%");
            
            
        }
        else if (a>b)
        {
            c = a-b;
            int  e =(c*100)/a;
        
            System.out.println("Loss - " +e+ "%");
        }
        else
        {
            System.out.println("No Profit, No Loss");
        }
       
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}