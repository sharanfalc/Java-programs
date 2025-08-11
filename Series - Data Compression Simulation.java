import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int r=sc.nextInt();
        int n=sc.nextInt();
        for (int i=0;i<n;i++)
        {
            double d=a*(Math.pow(r,i));
            int h=(int)d;
            System.out.print(h+" ");
        }
    }
}
