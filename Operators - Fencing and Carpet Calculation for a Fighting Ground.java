import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int d=s.nextInt();
        int p=2*(n+d);
        System.out.println("The required length is "+p +" m");
        int t=n*d;
        System.out.println("The required area of carpet is "+t +" sqm");
    }
}