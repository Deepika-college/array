package arrays;

import java.util.Scanner;

public class averageofelement {
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i]=scn.nextInt();
        }
        int sum=0;
        int average;
        for(int i=0;i<arr.length;i++) {
            sum = sum + arr[i];

        }
        average = sum / n;
        System.out.println(average);

    }
}
