import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=0;
        int count=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                temp +=i;
            }
         
        }
    if(temp==n){
        System.out.println("1");
    }
        else{
            System.out.println(temp);
        }
    }
}