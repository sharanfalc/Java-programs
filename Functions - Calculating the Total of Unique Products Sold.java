import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        int sum=0;
    for(int i=0;i<n;i++){
        boolean isUnique=true;
        if(i>0 && a[i]==a[i-1])
            isUnique=false;
        if(i<n-1 && a[i]==a[i+1])
            isUnique=false;
        if(isUnique)
            sum += a[i];
   
        }
         System.out.print(sum);
   }
}
    
    
    
    
