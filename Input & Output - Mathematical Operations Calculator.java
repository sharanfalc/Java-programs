import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner d=new Scanner(System.in);
        double num=d.nextDouble();
        double nub=d.nextDouble(); 
          
        double sqrt = Math.sqrt(num);
           System.out.println("Square Root of first number: "+sqrt);
        double result = Math.pow(num, nub);
        System.out.println("First number raised to the power of second number: "+result); 
        System.out.println("Absolute value of first number: "+num);
        System.out.println("Absolute value of second number: "+nub);

        
    }
}