import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    Scanner s=new Scanner(System.in);
        String t=s.nextLine();
        int r=s.nextInt();
        char ch=s.next().charAt(0);
        int count=0;
        for(int i=0;i<t.length();i++){
if(t.charAt(i)==ch){
    count++;
}
        }
    System.out.println(count);
    
    
    
    
    }
}