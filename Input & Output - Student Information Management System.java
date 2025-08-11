import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner n=new Scanner(System.in);
        String name=n.next();
        System.out.println("Name: "+name);
        int age=n.nextInt();
        System.out.println("Age: "+age);
        Float cg=n.nextFloat();
        cg=(int)(cg*100)/100.0f;
        System.out.println("CGPA: "+cg);
        String gr=n.next();
        System.out.println("Grade: "+gr);
        
    }
}