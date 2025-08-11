import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int temp=0;
        int tem=1;
        for(int i=0;i<a;i++){
        int c=temp+tem;
         temp=tem;
            tem=c;  
        }
        System.out.print(temp); 
    }
}