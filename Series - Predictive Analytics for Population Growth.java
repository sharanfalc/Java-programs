import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a=0;
        int b=1;
        int c=3;
        for(int i=0;i<n;i++){
            int tot=a+b+c;
            System.out.print(b+" ");
             a=b;
             b=c;
             c=tot;
            
        }
    }
}