import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if (n < 2) {
   System.out.println(0);
    return ;
        }
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int sum=arr[n-2];
        int su=arr[n-1];
        int y=sum+su;
        System.out.print(y);
     
}

    
    }
