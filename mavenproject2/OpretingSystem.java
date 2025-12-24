package com.mycompany.mavenproject2;

import java.util.Scanner;
public class OpretingSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
                                         
        System.out.println("Enter the A number : ");
        int a=0;
        
        try{
            a=Integer.parseInt(sc.nextLine());
        }catch(Exception ex){
            System.out .println(ex);
        }
        
        System.out.println("Enter the B number : ");
        int b=Integer.parseInt(sc.nextLine());
        
        int sum=a+b;
        System.out.println("Sum  = "+sum);
    }   
}       