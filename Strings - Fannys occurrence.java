import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    Scanner c=new Scanner(System.in);
        String s=c.nextLine();
        
           char t = c.next().charAt(0);
        for(int i=0;i<s.length();i++){
          
            if(s.charAt(i)!=t){
                System.out.print(s.charAt(i));
            }
               }
    }
    }
    
