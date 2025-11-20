/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

public class Overloading1 {
    int add(int a,int b){
        return a+b;
    }
    float add(float a,float b){
        return a+b;
    }
    float add(int a,float b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(double a,float b){
        return a+b;
    }
    public static void main(String[] args){
        Overloading1 o1=new Overloading1();
        System.out.println(o1.add(1, 2));
        System.out.println(o1.add((float)1,(float) 2));
        System.out.println(o1.add(1, (float)2));
        System.out.println(o1.add((double)1, (double)2));
        System.out.println(o1.add((double)1,(float)2));
    }
}
