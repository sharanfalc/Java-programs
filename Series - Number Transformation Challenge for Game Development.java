import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
    System.out.print(n+" ");
       while(n>=2){
            if(n%2==0 ){
                n=n/2;
                System.out.print(n+" ");
            
            }
        else{
        n=(n*3)+1;
             System.out.print(n+" ");
        }
           
            }
        }
    }

