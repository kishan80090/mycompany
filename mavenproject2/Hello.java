package com.mycompany.mavenproject2;

public class Hello {
    public static void main(String[] args) {
        int year=2024;
        if(year%400==0||year%4==0&&year!=0){
            System.out.println("leap year");
        }else{
            System.out.println("not leap year");
        }
    }
}