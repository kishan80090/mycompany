package com.mycompany.mavenproject2;
public class Dsa {
    public static void main(String[] args){
       int arr[]={1,2,3,5,7,4,8,9};
       int max=arr[0];
       for(int i=0;i<arr.length;i++){
           if(max<arr[i]){
               max=arr[i];
           }
       }
       int secondmax=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++){
           if(arr[i]<max && arr[i]>secondmax){
               secondmax=arr[i];
           }
       }
       System.out.println("Second Max : "+secondmax);
       System.out.println("First Max : "+max);
    }
}