package arrays;

import java.util.Scanner;

public class largest_element {
    int MIN_VALUE ;

    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        int n= scn.nextInt();
        int[] arr = new int[n];
        for(int i=0; i< arr.length;i++) {
            arr[i] = scn.nextInt();
        }

             int max;
             max = Integer.MIN_VALUE;
             for(int i=0;i<arr.length;i++){
                 if(max<arr[i]){
                     max=arr[i];
                 }

             }
        System.out.println(max);






    }
}
