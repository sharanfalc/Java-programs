import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
   Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        int n=sc.nextInt();
        int[][] mat1=new int[s][n];
        int[][] mat2 =new int[s][n];
        for(int i=0;i<s;i++){
            for(int j=0;j<n;j++){
                mat1[i][j]=sc.nextInt();
            }
        }
    for(int i=0;i<s;i++){
        for(int j=0;j<n;j++){
            mat2[i][j]=sc.nextInt();
        }
    }
        for(int i=0;i<s;i++){
            for(int j=0;j<n;j++){
                System.out.print((mat1[i][j]+mat2[i][j])+" ");
            }
            System.out.println();
        }
    }
}