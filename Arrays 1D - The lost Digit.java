import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
  Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         n=n-1;
        int[] arr=new int[n];
       
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        
        for(int i=1;i<=n;i++){
            if(i != arr[i-1]){
            System.out.println(i);
                return;
            }
}
     
}
        
    }
