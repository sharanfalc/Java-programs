import java.io.*;
import java.util.*;

public class Hello {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] parts =s.split(" ");
        int i,j;
        int max = parts[0].length();
        for(i=1;i<parts.length;i++)
        {
            if(parts[i].length()>max)
            {
                max = parts[i].length();
            }
            
        }
        System.out.print(max);
            
    }
}