import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
 int [] arr = new int[n];
     for(int i=0;i<n;i++){
         arr[i]=sc.nextInt();
       }     
        Arrays.sort(arr);
        int newElement=sc.nextInt();
        int[] newArr=new int[n+1];
        int i=0;
        while(i<n&&arr[i]<newElement){
            newArr[i]=arr[i];
            i++;
        }
        newArr[i]=newElement;
        while(i<n){
            newArr[i+1]=arr[i];
            i++;
        }
        for(int v:newArr){
            System.out.print(v+" ");
        }
      }    
     }