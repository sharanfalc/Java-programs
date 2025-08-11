import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        String a=s.next();
        String b= "rock";
        String c= "Paper";
        if(a.equalsIgnoreCase(b))
        {
            System.out.println("Paper");
        }
        else if(a.equalsIgnoreCase(c))
        {
            System.out.println("Scissors");
        }
        else
        {
            System.out.println("Rock");
        }
        
    }
}