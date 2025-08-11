import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        double a= 95.0;
        double b=20.5;
        for(int i=0;i<n;i++)
        {
            System.out.print(a +" ");
         a= a+b;
            
        }
    }
}
