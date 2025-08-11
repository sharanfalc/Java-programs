import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int N=s.nextInt();
        
        if(((N%4==0) && (N%100!=0)) || (N%400==0))
        {
            
        
        System.out.println("Schedule Event");
        
        }   

        else{
            System.out.println("No Event This Year");
        }
}
}