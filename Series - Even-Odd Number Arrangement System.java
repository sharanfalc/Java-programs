import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=2,j=0;i<=n+1 && j<=n+1;i++,j++){
            
            if(i%2==0){
                System.out.print(i+" ");
            }
    else{
        System.out.print(j+" ");
    }
            
            
          
        }
    }
}
    
