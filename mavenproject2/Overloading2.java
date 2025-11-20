/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

public class Overloading2 {
    float add(float a,int b,int c){
        return a+b+c;
    }
    float add(int a,float b,int c){
        return a+b+c;
    }
    float add(int a,int b,float c){
        return a+b+c;
    }
    public static void main(String[] args) {
        Overloading2 o2=new Overloading2();
        System.out.println(o2.add((float)1,2,3));
        System.out.println(o2.add(1,(float)2,3));
        System.out.println(o2.add(1,2,(float)3));
    }
}
