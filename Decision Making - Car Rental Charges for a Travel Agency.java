import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int i=s.nextInt();
            int j=s.nextInt();
            int k=s.nextInt();
            int l=s.nextInt();
        float t=l/60.0f;
        
        int tot=(int) Math.ceil(t);
       
        int o=j*i;
        
        int p=tot-j;
      
        int h=p*k;
        System.out.println(o+h);
        
        
    }
}