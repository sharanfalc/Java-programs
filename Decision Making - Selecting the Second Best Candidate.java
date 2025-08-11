import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
            Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int c=s.nextInt();
        if((a>=b && a<=c)|| (a>=c && a<=b))
        {
            System.out.println(a);
        }
        else if((b>=a && b<=c) || (b>=c && b<=a))
        {
            System.out.println(b);
        }
        else 
        {
            System.out.println(c);
        }
    }
}