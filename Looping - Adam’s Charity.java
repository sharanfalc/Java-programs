import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner n=new Scanner(System.in);
        int sh=n.nextInt();
        int sum=0;
        for(int i=1;i<=sh;i++){
             
            sum += i*i;
              
        }
        System.out.println(sum);
    
    }
}