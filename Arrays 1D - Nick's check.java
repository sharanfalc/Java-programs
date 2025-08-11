import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        Arrays.sort(arr);
        boolean isConsecutive=true;
        for(int i=0;i<n-1;i++){
        if(arr[i+1] != arr[i]+1){
            isConsecutive=false;
            break;
        }
        }
        if(isConsecutive){
            System.out.println("1");
            
        }
        else{
            System.out.println("0");
        }
      
    }
}