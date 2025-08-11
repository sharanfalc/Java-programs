import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int large=Integer.MIN_VALUE;
        int seclarge=Integer.MIN_VALUE;
        for(int num:arr){
            if(num>large){
                seclarge = large;
                large = num;
            }
            else if(num > seclarge && num<large ){
                seclarge=num;
            }
        }
            int count=0;
            for(int num:arr){
                if(num==seclarge){
                    count++;
                }
            }
            if(seclarge==Integer.MIN_VALUE){
                System.out.println("0");
            }
        else{
            System.out.println(count);
        }
}
    
    
    }
