import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s=new Scanner(System.in);
        int d=s.nextInt();
        int f=s.nextInt();
        
        System.out.println("The number of friends in each team is "+d/f+ " and left out is "+d%f);
    }
}