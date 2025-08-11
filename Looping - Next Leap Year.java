import java.io.*;
import java.util.*;


public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner n=new Scanner(System.in);
        int a=n.nextInt();
      
        
            if(((a%4==0) && (a%100!=0))|| (a%400==0))
            {
                System.out.println(a);
            }
           else
           {
            int d=a%4;
               int y=a-d;
               System.out.println(y+4);
            
}
        
    }
}
