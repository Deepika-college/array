package arrays;

import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int[] arr=new int[n];
        for(int i = 0; i<arr.length;i++){
            arr[i]=scn.nextInt();
        }
        System.out.println("Enter the number : ");
        int a= scn.nextInt();

        for(int i=0; i<arr.length;i++){
            if(arr[i]==a){
                System.out.println(i);
            }
        }

    }
}





