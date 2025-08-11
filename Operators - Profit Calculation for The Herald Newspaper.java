import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        int j=sc.nextInt();
        int k=sc.nextInt();
        int tot=i*j;
        

        int t=(i*k)+100;

if(tot<t)
    {
    
        t=-t;
      }  
        int pr=tot-t;
        System.out.println(pr);
        
    }
}