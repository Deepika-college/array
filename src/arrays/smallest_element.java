package arrays;

import java.util. Scanner;
public class smallest_element {
    public static void main(String[] args){
      Scanner scn=new Scanner(System.in);
      int n = scn.nextInt();
      int[] arr= new int[n];
      for(int i=0; i< arr.length;i++){
          arr[i]= scn.nextInt();
      }
      int min;
      min = Integer.MAX_VALUE;
      for(int i=0; i<arr.length;i++){
          if(min>arr[i]){
              min=arr[i];
          }
      }
        System.out.println(min);
    }
}
